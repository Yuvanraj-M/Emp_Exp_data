package com.example.FullStack.service;

import com.example.FullStack.model.Employee;
import com.example.FullStack.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Objects;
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

    public Employee getEmployeeById(Long id) {
        Optional<Employee> employee = employeeRepository.findById(id);
        return employee.get();
    }
    public Employee updateEmployee(Long id, Employee updatedEmployee) {
        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

        if (Objects.nonNull(updatedEmployee.getName()) && !"".equalsIgnoreCase(updatedEmployee.getName())) {
            existingEmployee.setName(updatedEmployee.getName());
        }

        if (Objects.nonNull(updatedEmployee.getEmail()) && !"".equalsIgnoreCase(updatedEmployee.getEmail())) {
            existingEmployee.setEmail(updatedEmployee.getEmail());
        }

        if (Objects.nonNull(updatedEmployee.getMobileNumber()) && !"".equalsIgnoreCase(updatedEmployee.getMobileNumber())) {
            existingEmployee.setMobileNumber(updatedEmployee.getMobileNumber());
        }

        if (Objects.nonNull(updatedEmployee.getDateOfBirth())) {
            existingEmployee.setDateOfBirth(updatedEmployee.getDateOfBirth());
        }

        if (Objects.nonNull(updatedEmployee.getAddress()) && !"".equalsIgnoreCase(updatedEmployee.getAddress())) {
            existingEmployee.setAddress(updatedEmployee.getAddress());
        }

        if (Objects.nonNull(updatedEmployee.getExperiences()) && !updatedEmployee.getExperiences().isEmpty()) {
            existingEmployee.setExperiences(updatedEmployee.getExperiences());
        }

        if (updatedEmployee.getTotalExperience() > 0) {
            existingEmployee.setTotalExperience(updatedEmployee.getTotalExperience());
        }

        return employeeRepository.save(existingEmployee);
    }


    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }


    public int getTotalEmployeeCount() {
        return employeeRepository.countAllEmployees();
    }
}
