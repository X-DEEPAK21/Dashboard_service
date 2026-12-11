package com.job.dashboard.service;

import com.job.dashboard.exception.EmailNotFoundException;
import com.job.dashboard.model.Recruiter;
import com.job.dashboard.repository.RecruiterRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final RecruiterRepository userRepository;
    private final ModelMapper modelMapper;


    public Recruiter findByEmail(String email) {
        Optional<Recruiter> realUser = userRepository.findByEmail(email);
        if(realUser.isEmpty()){
            throw new EmailNotFoundException("Email not found");
        }
        return realUser.get();

    }

    public Recruiter findById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found: " + id));
    }
}
