package com.job.dashboard.respdto;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApplicationResponseDto {

    private Long applicationId;
    private String message;
}
