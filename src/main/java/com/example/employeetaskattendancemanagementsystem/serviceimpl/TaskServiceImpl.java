package com.example.employeetaskattendancemanagementsystem.serviceimpl;

import com.example.employeetaskattendancemanagementsystem.entity.Task;
import com.example.employeetaskattendancemanagementsystem.exception.TaskNotFoundException;
import com.example.employeetaskattendancemanagementsystem.repository.TaskRepository;
import com.example.employeetaskattendancemanagementsystem.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Override
    public Task saveTask(Task task) {
        return taskRepository.save(task);
    }

    @Override
    public Task updateTask(Task task) {
        Task oldTask = taskRepository.findById(task.getTaskId())
                .orElseThrow(() -> new TaskNotFoundException("Task not found"));

        oldTask.setEmployee(task.getEmployee());
        oldTask.setTaskName(task.getTaskName());
        oldTask.setDescription(task.getDescription());
        oldTask.setDeadline(task.getDeadline());
        oldTask.setStatus(task.getStatus());

        return taskRepository.save(oldTask);
    }

    @Override
    public void deleteTask(Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new TaskNotFoundException("Task not found"));
        taskRepository.delete(task);
    }

    @Override
    public Task getTaskById(Long taskId) {
        return taskRepository.findById(taskId)
                .orElseThrow(() -> new TaskNotFoundException("Task not found"));
    }

    @Override
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
}
