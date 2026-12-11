package com.job.dashboard.respdto;

import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class JobCreationResponseDto {

    private Long id;

    private String title;

    private String description;

    private String requiredSkills;

    private Integer applicationLimit;

    private Integer applicationCount;

    private String status;

    private LocalDateTime createdAt;

    private LocalDate deadline;

    private String applicationLink;

}
