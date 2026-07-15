package com.example.employeetaskattendancemanagementsystem.service;

import com.example.employeetaskattendancemanagementsystem.entity.Attendance;

import java.util.List;

public interface AttendanceService {
    Attendance saveAttendance(Attendance attendance);
    Attendance updateAttendance(Attendance attendance);
    void deleteAttendance(Long attendanceId);
    Attendance getAttendanceById(Long attendanceId);
    List<Attendance> getAllAttendances();
}
