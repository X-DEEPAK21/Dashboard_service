package com.job.dashboard.reqdto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class LoginRequestDto {

    @Email(message = "Not valid Email")
    @NotBlank(message = "Cannot be blank")
    String email;
    @NotBlank(message = "Cannot be blank")
    @NotNull(message = "Cannot be Null")
    String password;
}
