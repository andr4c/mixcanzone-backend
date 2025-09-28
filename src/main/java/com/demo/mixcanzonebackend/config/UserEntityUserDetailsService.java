package com.demo.mixcanzonebackend.config;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.demo.mixcanzonebackend.entity.UserEntity;
import com.demo.mixcanzonebackend.repository.UserRepository;

import java.util.Optional;

@Component
public class UserEntityUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public UserEntityUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<UserEntity> user = userRepository.findByUserName(username);

        return user.map(UserEntityUserDetails::new)
                .orElseThrow(() -> new UsernameNotFoundException("User '" + username + "' not found."));
    }
}
