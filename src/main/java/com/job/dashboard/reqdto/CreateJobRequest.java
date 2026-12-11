package com.job.dashboard.reqdto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CreateJobRequest {

    @NotNull
    @NotBlank(message = "require for creating a job ")
    private String title;

    @NotBlank(message = "require for creating a job ")
    private String description;

    @NotBlank(message = "require for creating a job ")
    private String requiredSkills;

    @NotBlank(message = "require for creating a job ")
    private Integer applicationLimit;
}
