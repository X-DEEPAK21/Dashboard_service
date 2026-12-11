package com.job.dashboard.repository;

import com.job.dashboard.exception.JobDuplicateException;
import com.job.dashboard.exception.JobNotExist;
import com.job.dashboard.exception.JobStatusException;
import com.job.dashboard.exception.MaxApplicantReached;
import com.job.dashboard.model.Application;
import com.job.dashboard.model.ApplicationStatus;
import com.job.dashboard.model.Job;
import com.job.dashboard.model.ProcessingStatus;
import com.job.dashboard.reqdto.ApplicationRequestDto;
import com.job.dashboard.respdto.ApplicationResponseDto;
import com.job.dashboard.resume_storage.ResumeStorageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final JobRepository jobRepository;
    private final ApplicationRepository applicationRepository;
    private final ResumeStorageService resumeStorageService;

    @Transactional
    public ApplicationResponseDto apply(ApplicationRequestDto request,String token){

        Job job = jobRepository.findByPublicToken(token)
                .orElseThrow(() ->
                        new JobNotExist("Job not found"));

        if (job.getStatus() == null || job.getStatus().equalsIgnoreCase("closed")) {
            throw new JobStatusException(
                    "This job is not accepting applications"
            );
        }


        // check job Application  duplicate

        String email = request.getApplicantEmail()
                .trim()
                .toLowerCase(Locale.ROOT);

        // 4. Check duplicate application
        boolean alreadyApplied = applicationRepository.existsByJob_IdAndApplicantEmail(job.getId(), email);


        if (alreadyApplied) {
            throw new JobDuplicateException(
                    "You have already applied for this job"
            );
        }

        // update the job count //increment
        if (job.getApplicationCount() >= job.getApplicationLimit()) {
            throw new MaxApplicantReached("Application limit reached");
        }

        // 5. Validate resume
        resumeStorageService.validateResume(request.getResume());


        //6
        String resumePath =
                resumeStorageService.storeResume(request.getResume());

        Application application=Application.builder().applicantName(request.getApplicantName().trim())
                        .applicantEmail(request.getApplicantEmail())
                                .phone(request.getPhone())
                                        .resumePath(resumePath)
                                                .job(job)
                                                        .appliedAt(LocalDateTime.now())
                .applicationStatus(ApplicationStatus.APPLIED)
                        .processingStatus(ProcessingStatus.PENDING).build();



        Application savedApplication = applicationRepository.save(application);

        //increment the count of job applicant
        job.setApplicationCount(job.getApplicationCount() + 1);

        //
        // Automatically close job when limit is reached
        if (job.getApplicationCount() >= job.getApplicationLimit()) {
            job.setStatus("CLOSED");
        }


        return ApplicationResponseDto.builder()
                .applicationId(savedApplication.getId())
                .message("Application submitted successfully").build();

    }




}
