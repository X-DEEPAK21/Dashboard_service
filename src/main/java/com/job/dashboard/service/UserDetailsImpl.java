package com.job.dashboard.service;

import com.job.dashboard.model.Recruiter;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class UserDetailsImpl implements UserDetails {


    public UserDetailsImpl(Recruiter recruiter) {
        this.recruiter = recruiter;
    }

    public Recruiter getRecruiter() {

        return recruiter;
    }

    private Recruiter recruiter;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(recruiter.getRole().name()));
    }

    @Override
    public @Nullable String getPassword() {
        return recruiter.getPassword();
    }

    @Override
    public String getUsername() {
        return recruiter.getEmail();
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return recruiter.getIsActive();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }
}
