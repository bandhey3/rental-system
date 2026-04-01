package com.tsf.rentalsystem.controller;

import com.tsf.rentalsystem.exception.ResourceNotFoundException;
import com.tsf.rentalsystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;

@RequiredArgsConstructor
public abstract class BaseController {

    protected final UserRepository userRepository;

    protected Long resolveUserId(UserDetails userDetails) {
        return userRepository.findByEmail(userDetails.getUsername())
                .map(u -> u.getId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}
