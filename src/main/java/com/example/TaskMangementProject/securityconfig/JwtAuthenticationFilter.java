package com.example.TaskMangementProject.securityconfig;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    @Autowired
    private JwtTokenProvider jwtTokenProvider;
    @Autowired
    private CustomUserDetailService customUserDetailService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        //get the token from the header
        //we should need to check the token is valid or not
        //if the token is valid then we load the user and setAuthentication
        //if the token is not valid then we will throw an exception
        String token = getTokenFromRequest(request);
        boolean isValid = jwtTokenProvider.validateToken(token);
          if(isValid) {
              String email = jwtTokenProvider.getEmailFromToken(token);
              UserDetails userDetails = customUserDetailService.loadUserByUsername(email);
              UsernamePasswordAuthenticationToken authentication=new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
              SecurityContextHolder.getContext().setAuthentication(authentication);
          }
        filterChain.doFilter(request,response);
    }
    private String getTokenFromRequest(HttpServletRequest request) {//whne data is pass from the header we use the httpservletrequest to get the data from  header and if it is token we will get the token from the header
        String bearerToken = request.getHeader("Authorization");
        if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }

}
