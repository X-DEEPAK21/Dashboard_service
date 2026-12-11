package com.job.dashboard.auth;

import com.job.dashboard.reqdto.LoginRequestDto;
import com.job.dashboard.reqdto.Registration;
import com.job.dashboard.respdto.LoginApiResponse;
import com.job.dashboard.respdto.LoginResponseDto;
import com.job.dashboard.respdto.RegistrationResponse;
import com.job.dashboard.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;
@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("api/auth")
public class AuthController {

    private final AuthService authService;
    private final TokenExtract tokenExtract;

    @PostMapping("/register")
    public ResponseEntity<RegistrationResponse> createUser(@Valid @RequestBody Registration registration) {
        log.info("Received registration request for email: {}",
                registration.getEmail());
        RegistrationResponse response = authService.register(registration);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginApiResponse> login(@Valid @RequestBody LoginRequestDto loginRequestDto, HttpServletRequest httpRequest
            , HttpServletResponse httpResponse) {
        log.info("received request for login ");
        LoginResponseDto loginResponseDto = authService.login(loginRequestDto);

        ResponseCookie accessCookie = ResponseCookie.from(
                        "accessToken",
                        loginResponseDto.getAccessToken()
                )
                .httpOnly(true)
                .secure(false) // for browser testing
                .sameSite("Strict")
                .path("/")
                .maxAge(Duration.ofMinutes(15))
                .build();

        ResponseCookie refreshCookie = ResponseCookie.from(
                        "refreshToken",
                        loginResponseDto.getRefreshToken()
                )
                .httpOnly(true)
                .secure(false) // // for browser testing
                .sameSite("Strict")
                .path("/api")
                .maxAge(Duration.ofDays(30))
                .build();

        httpResponse.addHeader(
                HttpHeaders.SET_COOKIE,
                accessCookie.toString()
        );

        httpResponse.addHeader(
                HttpHeaders.SET_COOKIE,
                refreshCookie.toString()
        );

        LoginApiResponse response = new LoginApiResponse(true, "Login successful");

        return ResponseEntity.ok(response);
    }



@PostMapping("/refresh")
public ResponseEntity<Void> refresh(HttpServletRequest request, HttpServletResponse response) {
    String refreshToken = tokenExtract.getCookieValue(request, "refreshToken");

    if (refreshToken == null) {
        return ResponseEntity
                .status(HttpStatus.UNAUTHORIZED)
                .build();
    }
    LoginResponseDto loginResponseDto = authService.refreshToken(refreshToken);

    ResponseCookie accessCookie =
            ResponseCookie.from(
                            "accessToken",
                            loginResponseDto.getAccessToken()
                    )
                    .httpOnly(true)
                    .secure(false) // true in production HTTPS
                    .path("/")
                    .maxAge(Duration.ofMinutes(15))
                    .sameSite("Strict")
                    .build();

    response.addHeader(
            HttpHeaders.SET_COOKIE,
            accessCookie.toString()
    );

    return ResponseEntity.ok().build();
}

// create the delete api here





}
