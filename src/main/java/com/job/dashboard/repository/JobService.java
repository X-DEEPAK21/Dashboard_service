package com.job.dashboard.repository;

import com.job.dashboard.model.Job;
import com.job.dashboard.model.Recruiter;
import com.job.dashboard.reqdto.CreateJobRequest;
import com.job.dashboard.respdto.JobCreationResponseDto;
import com.job.dashboard.service.UserDetailsImpl;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@AllArgsConstructor
public class JobService {


    private final JobRepository jobRepository;
    private final RecruiterRepository recruiterRepository;

    @Value("${app.frontend-url}")
    private final String frontendUrl;

    @Transactional
    public JobCreationResponseDto createJob(CreateJobRequest request, Authentication authentication) {

        String email = ((UserDetailsImpl) authentication.getPrincipal()).getRecruiter().getEmail();

        Recruiter recruiter = recruiterRepository.findByEmail(email).orElseThrow(() ->
                new RuntimeException("Recruiter not found"));

        // 3. Create a new Job object

        Job job = Job.builder().title(request.getTitle())
                .description(request.getDescription())
                .requiredSkills(request.getRequiredSkills())
                .applicationLimit(request.getApplicationLimit())
                .applicationCount(0)
                .publicToken(UUID.randomUUID().toString())
                .status("OPEN")
                .recruiter(recruiter).build();


        Job savedJob = jobRepository.save(job);

        // Create Response Dto
        JobCreationResponseDto response = JobCreationResponseDto.builder().
                id(savedJob.getId())
                .title(savedJob.getTitle())
                .description(savedJob.getDescription())
                .requiredSkills(savedJob.getRequiredSkills())
                .applicationLimit(savedJob.getApplicationLimit())
                .applicationCount(savedJob.getApplicationCount())
                .status(savedJob.getStatus())
                .createdAt(savedJob.getCreatedAt())
                .applicationLink(frontendUrl + "/apply" + savedJob.getPublicToken())
                .build();


        return response;
    }
}
