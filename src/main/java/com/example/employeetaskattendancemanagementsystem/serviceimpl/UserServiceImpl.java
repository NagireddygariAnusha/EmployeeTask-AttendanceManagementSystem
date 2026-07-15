package com.example.employeetaskattendancemanagementsystem.serviceimpl;

import com.example.employeetaskattendancemanagementsystem.entity.User;
import com.example.employeetaskattendancemanagementsystem.exception.UserAlreadyExistsException;
import com.example.employeetaskattendancemanagementsystem.exception.UserNotFoundException;
import com.example.employeetaskattendancemanagementsystem.repository.UserRepository;
import com.example.employeetaskattendancemanagementsystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User registerUser(User user) {
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new UserAlreadyExistsException("User already exists");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("USER");
        return userRepository.save(user);
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
    }
}
