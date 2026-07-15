package com.example.employeetaskattendancemanagementsystem.service;

import com.example.employeetaskattendancemanagementsystem.entity.User;

public interface UserService {
    User registerUser(User user);
    User findByUsername(String username);
}
