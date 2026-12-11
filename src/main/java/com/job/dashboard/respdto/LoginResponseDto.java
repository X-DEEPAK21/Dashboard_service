package com.job.dashboard.respdto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Setter
@Getter
public class LoginResponseDto {
    Long userId;
    String accessToken;
    String refreshToken;

}
