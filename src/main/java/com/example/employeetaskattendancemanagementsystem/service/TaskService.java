package com.example.employeetaskattendancemanagementsystem.service;

import com.example.employeetaskattendancemanagementsystem.entity.Task;

import java.util.List;

public interface TaskService {
    Task saveTask(Task task);
    Task updateTask(Task task);
    void deleteTask(Long taskId);
    Task getTaskById(Long taskId);
    List<Task> getAllTasks();
}
