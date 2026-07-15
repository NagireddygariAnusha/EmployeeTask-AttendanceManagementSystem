package com.example.employeetaskattendancemanagementsystem.serviceimpl;

import com.example.employeetaskattendancemanagementsystem.entity.Employee;
import com.example.employeetaskattendancemanagementsystem.exception.EmployeeNotFoundException;
import com.example.employeetaskattendancemanagementsystem.repository.EmployeeRepository;
import com.example.employeetaskattendancemanagementsystem.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public Employee updateEmployee(Employee employee) {
        Employee oldEmployee = employeeRepository.findById(employee.getEmployeeId())
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));

        oldEmployee.setEmployeeName(employee.getEmployeeName());
        oldEmployee.setEmail(employee.getEmail());
        oldEmployee.setDepartment(employee.getDepartment());
        oldEmployee.setDesignation(employee.getDesignation());

        return employeeRepository.save(oldEmployee);
    }

    @Override
    public void deleteEmployee(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
        employeeRepository.delete(employee);
    }

    @Override
    public Employee getEmployeeById(Long employeeId) {
        return employeeRepository.findById(employeeId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found"));
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
}
