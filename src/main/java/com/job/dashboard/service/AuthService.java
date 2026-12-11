package com.job.dashboard.service;

import com.job.dashboard.exception.EmailAlreadyExistsException;
import com.job.dashboard.model.Recruiter;
import com.job.dashboard.model.Role;
import com.job.dashboard.repository.RecruiterRepository;
import com.job.dashboard.reqdto.LoginRequestDto;
import com.job.dashboard.reqdto.Registration;
import com.job.dashboard.respdto.LoginResponseDto;
import com.job.dashboard.respdto.RegistrationResponse;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final RecruiterRepository recruiterRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final Token Jwttoken;

    @Transactional
    public RegistrationResponse register(Registration request){
        log.info("Starting user registration for email: {}", request.getEmail());

        if (recruiterRepository.existsByEmail(request.getEmail())) {

            log.warn("Registration failed. Email already exists: {}",
                    request.getEmail());

            throw new EmailAlreadyExistsException(
                    "User already exists with email: " + request.getEmail()
            );
        }

        Recruiter user = Recruiter.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .isActive(true)
                .role(Role.USER) //setRole()
                .build();

        Recruiter savedRecruiter = recruiterRepository.save(user);

        return RegistrationResponse.builder()
                .id(savedRecruiter.getId())
                .name(savedRecruiter.getName())
                .email(savedRecruiter.getEmail())
                .message("User registered successfully, Lets redirect to Login")
                .build();
    }

    public LoginResponseDto login(LoginRequestDto loginRequestDto){
        UsernamePasswordAuthenticationToken token=new UsernamePasswordAuthenticationToken(loginRequestDto.getEmail(),loginRequestDto.getPassword());
        Authentication authentication=authenticationManager.authenticate(token);
        Recruiter recruiter  =((UserDetailsImpl)authentication.getPrincipal()).getRecruiter();

        String accessToken= Jwttoken.generateAccessToken(recruiter);
        String refreshToken=Jwttoken.generateRefreshToken(recruiter);
        return LoginResponseDto.builder().userId(recruiter.getId())
                .refreshToken(refreshToken)
                .accessToken(accessToken)
                .build();
    }

    public LoginResponseDto refreshToken(String refreshToken) {
        Long userId = Jwttoken.getUserIdFromToken(refreshToken);
        Recruiter recruiter =recruiterRepository.findById(userId).get();
        String accessToken = Jwttoken.generateAccessToken(recruiter);

        return LoginResponseDto.builder().userId(recruiter.getId())
                .accessToken(accessToken)
                .refreshToken(refreshToken).build();
    }

}
