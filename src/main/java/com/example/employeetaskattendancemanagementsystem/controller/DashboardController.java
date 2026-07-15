package com.example.employeetaskattendancemanagementsystem.controller;

import com.example.employeetaskattendancemanagementsystem.repository.AttendanceRepository;
import com.example.employeetaskattendancemanagementsystem.repository.EmployeeRepository;
import com.example.employeetaskattendancemanagementsystem.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private TaskRepository taskRepository;

    @GetMapping
    public ResponseEntity<Map<String, Long>> getDashboardData() {
        Map<String, Long> data = new HashMap<>();
        data.put("totalEmployees", employeeRepository.count());
        data.put("totalAttendances", attendanceRepository.count());
        data.put("totalTasks", taskRepository.count());
        return ResponseEntity.ok(data);
    }
}
