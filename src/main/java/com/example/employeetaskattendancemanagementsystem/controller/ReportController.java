package com.example.employeetaskattendancemanagementsystem.controller;

import com.example.employeetaskattendancemanagementsystem.entity.Attendance;
import com.example.employeetaskattendancemanagementsystem.entity.Task;
import com.example.employeetaskattendancemanagementsystem.repository.AttendanceRepository;
import com.example.employeetaskattendancemanagementsystem.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/reports")
public class ReportController {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private TaskRepository taskRepository;

    @GetMapping("/attendance")
    public ResponseEntity<List<Attendance>> getAttendanceReport() {
        return ResponseEntity.ok(attendanceRepository.findAll());
    }

    @GetMapping("/task")
    public ResponseEntity<List<Task>> getTaskReport() {
        return ResponseEntity.ok(taskRepository.findAll());
    }
}
