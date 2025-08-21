package com.shteydle.top.reviews.service;

import com.shteydle.top.reviews.entity.Company;
import com.shteydle.top.reviews.entity.User;
import com.shteydle.top.reviews.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getUser(Long id) {
        return userRepository.findById(id).orElseThrow();
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username)
                .map(user -> {
                            com.shteydle.top.reviews.dto.UserDetails userDetails = new com.shteydle.top.reviews.dto.UserDetails(
                                    user.getUsername(),
                                    user.getPassword(),
                                    Collections.singleton(user.getRole()));
                            userDetails.setFullName(user.getFullName());
                            userDetails.setEmail(user.getEmail());
                    System.out.println(userDetails);
                            return userDetails;
                        }
                ).orElseThrow(() -> new UsernameNotFoundException("Failed to retrieve user: " + username));
    }
}
