package com.job.dashboard.controller;

import com.job.dashboard.repository.JobService;
import com.job.dashboard.reqdto.CreateJobRequest;
import com.job.dashboard.respdto.JobCreationResponseDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@Slf4j
@RequestMapping("api/job")
public class ReqController {

    private final JobService jobService;

    @PostMapping("/create")
    public ResponseEntity<JobCreationResponseDto> createJob(@RequestBody  CreateJobRequest createJobRequest){

      Authentication authentication= SecurityContextHolder.getContext().getAuthentication();

       JobCreationResponseDto jobCreationResponseDto = jobService.createJob(createJobRequest,authentication);

       return ResponseEntity.status(HttpStatus.CREATED).body(jobCreationResponseDto);

    }

}
