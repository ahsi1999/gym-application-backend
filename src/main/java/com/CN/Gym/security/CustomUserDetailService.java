package com.CN.Gym.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.CN.Gym.model.User;
import com.CN.Gym.repository.UserRepository;


@Service
public class CustomUserDetailService implements UserDetailsService {

	/*
	 1. Autowire the necessary dependencies and override the interface methods.
	 */
	@Autowired
private final UserRepository userRepository;

public CustomUserDetailService(UserRepository userRepository) {
    this.userRepository = userRepository;
}

@Override
public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

    return user; 
}

}
