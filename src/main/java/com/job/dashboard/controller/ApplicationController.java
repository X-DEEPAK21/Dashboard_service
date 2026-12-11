package com.job.dashboard.controller;

import com.job.dashboard.repository.ApplicationService;
import com.job.dashboard.reqdto.ApplicationRequestDto;
import com.job.dashboard.respdto.ApplicationResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Slf4j
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class ApplicationController {

    final ApplicationService applicationService;


    @PostMapping(value = "/{token}/applications", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> applyJob(@PathVariable String token,@Valid @ModelAttribute ApplicationRequestDto applicationRequestDto){

        ApplicationResponseDto response = applicationService.apply(applicationRequestDto,token);

        return ResponseEntity.ok(response);

    }

}
