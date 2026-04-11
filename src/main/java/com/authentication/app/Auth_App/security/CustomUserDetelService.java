package com.authentication.app.Auth_App.security;

import com.authentication.app.Auth_App.entities.User;
import com.authentication.app.Auth_App.exceptions.ResourceNotFoundException;
import com.authentication.app.Auth_App.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetelService implements UserDetailsService {
    private final UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(username).orElseThrow(() -> new ResourceNotFoundException("Invelid Email or Psswrd !!"));
        return user;
    }
}
