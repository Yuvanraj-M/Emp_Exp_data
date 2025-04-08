package com.example.FullStack.service;

import com.example.FullStack.model.Employee;
import com.example.FullStack.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Optional<Employee> getEmployeeById(Long id) {
        return employeeRepository.findById(id);
    }
    public Employee updateEmployee(Long id, Employee updatedEmployee) {
        return employeeRepository.findById(id)
                .map(employee -> {
                    employee.setName(updatedEmployee.getName());
                    employee.setEmail(updatedEmployee.getEmail());
                    employee.setMobileNumber(updatedEmployee.getMobileNumber());
                    employee.setDateOfBirth(updatedEmployee.getDateOfBirth());
                    employee.setAddress(updatedEmployee.getAddress());
                    employee.setExperiences(updatedEmployee.getExperiences());
                    employee.setTotalExperience(updatedEmployee.getTotalExperience());
                    return employeeRepository.save(employee);
                })
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
    }


    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
}
