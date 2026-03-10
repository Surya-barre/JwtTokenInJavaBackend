package com.example.TaskMangementProject.securityconfig;

import com.example.TaskMangementProject.entity.Users;
import com.example.TaskMangementProject.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Service
public class CustomUserDetailService implements UserDetailsService {
      @Autowired
      private UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Users user=userRepository.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("User not found with email: "+email));

        Set<String> roles=new HashSet<>();
        roles.add("ROLE_ADMIN");
            return new User(user.getEmail(),user.getPassword(),getAuthorities(roles));
    }
    private Collection<? extends GrantedAuthority> getAuthorities(Set<String> roles) {
        Set<GrantedAuthority> authorities = new HashSet<>();
        for (String role : roles) {
            authorities.add(new SimpleGrantedAuthority(role));
        }
        return authorities;
    }
}
