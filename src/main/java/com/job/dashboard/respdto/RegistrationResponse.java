package com.job.dashboard.respdto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegistrationResponse {

    Long id;
    String name;
    String email;
    String message;
}
