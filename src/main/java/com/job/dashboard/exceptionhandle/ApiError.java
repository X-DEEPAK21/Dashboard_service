package com.job.dashboard.exceptionhandle;

import lombok.*;

import java.time.LocalDateTime;

@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ApiError {
           Integer status;
             String message;
            LocalDateTime timestamp;
}
