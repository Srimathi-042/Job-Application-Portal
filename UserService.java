
package com.jobportal.service;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.jobportal.model.User;
import com.jobportal.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder =
            new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String registerUser(User user, String confirmPassword) {

        if (!user.getPassword().equals(confirmPassword)) {
            return "Passwords do not match";
        }

        if (userRepository.existsByEmail(user.getEmail())) {
            return "Email already registered";
        }

        user.setPassword(
            passwordEncoder.encode(user.getPassword())
        );

        userRepository.save(user);

        return "Registration successful";
    }
        public boolean loginUser(String email, String password) {

            User user = userRepository.findByEmail(email);

            if (user == null) {
                return false;
            }

            return passwordEncoder.matches(password, user.getPassword());
        
    }
}

