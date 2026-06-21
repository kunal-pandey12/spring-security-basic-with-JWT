package com.spring.security.role.Po4.service;

import com.spring.security.role.Po4.entity.AppUser;
import com.spring.security.role.Po4.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        AppUser user=userRepo.findByUsername(username)
                .orElseThrow(()-> new UsernameNotFoundException("User not found"+username));
        System.out.println("Found username"+user.getUsername()+"/"+user.getUsername());

        return new User(user.getUsername(),
                user.getPassword(),
                user.isEnabled(),
                true,
                true,
                true,
                user.getRole().stream()
                        .map(role ->new SimpleGrantedAuthority(role.getName()))
                        .toList()
        );
    }
}
