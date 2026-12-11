package com.job.dashboard.auth;

import com.job.dashboard.model.Recruiter;
import com.job.dashboard.service.Token;
import com.job.dashboard.service.UserDetailsImpl;
import com.job.dashboard.service.UserService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;

@Component
public class JwtVerify extends OncePerRequestFilter {

    @Autowired
    Token token_class;
    @Autowired
    UserService userService;
    @Autowired
    TokenExtract tokenExtract;
    @Autowired
    @Qualifier("handlerExceptionResolver")
    private HandlerExceptionResolver handlerExceptionResolver;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        try {
            final String accessToken=tokenExtract.getCookieValue(
                    request,
                    "accessToken"
            );
            if (accessToken == null) {
                filterChain.doFilter(request, response);
                return;
            }

            //Exception Handling Required
            if (accessToken != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                Long id = token_class.getUserIdFromToken(accessToken);
                Recruiter user1 = userService.findById(id);
                if (user1.getIsActive()== false) {
                    throw new LockedException("User is Blocked");
                }
                UserDetailsImpl userDetails = new UserDetailsImpl(user1);


                UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken
                        = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(usernamePasswordAuthenticationToken);
            }
            filterChain.doFilter(request, response);
        }catch (Exception ex){
            handlerExceptionResolver.resolveException(request, response, null, ex);
        }
    }
}
