package com.job.dashboard.service;

import com.job.dashboard.model.Recruiter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class LoginDetails implements UserDetailsService {

    @Autowired
    UserService userService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
         Recruiter recruiter= userService.findByEmail(username);
        if(recruiter.getIsActive()==false){
            throw new LockedException("User is Blocked");
        }
        return new UserDetailsImpl(recruiter);
    }
}
