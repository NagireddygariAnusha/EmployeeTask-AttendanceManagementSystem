package com.example.employeetaskattendancemanagementsystem.serviceimpl;

import com.example.employeetaskattendancemanagementsystem.entity.Attendance;
import com.example.employeetaskattendancemanagementsystem.exception.AttendanceNotFoundException;
import com.example.employeetaskattendancemanagementsystem.repository.AttendanceRepository;
import com.example.employeetaskattendancemanagementsystem.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Override
    public Attendance saveAttendance(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }

    @Override
    public Attendance updateAttendance(Attendance attendance) {
        Attendance oldAttendance = attendanceRepository.findById(attendance.getAttendanceId())
                .orElseThrow(() -> new AttendanceNotFoundException("Attendance not found"));

        oldAttendance.setEmployee(attendance.getEmployee());
        oldAttendance.setAttendanceDate(attendance.getAttendanceDate());
        oldAttendance.setStatus(attendance.getStatus());

        return attendanceRepository.save(oldAttendance);
    }

    @Override
    public void deleteAttendance(Long attendanceId) {
        Attendance attendance = attendanceRepository.findById(attendanceId)
                .orElseThrow(() -> new AttendanceNotFoundException("Attendance not found"));
        attendanceRepository.delete(attendance);
    }

    @Override
    public Attendance getAttendanceById(Long attendanceId) {
        return attendanceRepository.findById(attendanceId)
                .orElseThrow(() -> new AttendanceNotFoundException("Attendance not found"));
    }

    @Override
    public List<Attendance> getAllAttendances() {
        return attendanceRepository.findAll();
    }
}
