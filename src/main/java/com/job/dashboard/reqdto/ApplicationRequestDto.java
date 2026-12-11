package com.job.dashboard.reqdto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.multipart.MultipartFile;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ApplicationRequestDto {

    @NotBlank(message = "Name is required")
    @Size(max = 100)
    private String applicantName;


    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email")
    private String applicantEmail;

    @NotBlank(message = "Phone is required")
    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Enter a valid 10 digit phone number"
    )
    private String phone;

    @NotNull(message = "Resume is required")
    private MultipartFile resume;

}
