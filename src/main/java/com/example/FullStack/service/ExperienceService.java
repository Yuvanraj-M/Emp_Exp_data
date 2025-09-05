package com.example.FullStack.service;

import com.example.FullStack.model.Employee;
import com.example.FullStack.model.Experience;
import com.example.FullStack.repository.EmployeeRepository;
import com.example.FullStack.repository.ExperienceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ExperienceService {

    @Autowired
    private ExperienceRepository experienceRepository;

    @Autowired
    private EmployeeRepository employeeRepository;


    public Experience addExperience(Long empId, Experience experience) {
        Employee employee = employeeRepository.findById(empId)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + empId));
        experience.setEmployee(employee);
        return experienceRepository.save(experience);
    }


    public List<Experience> getAllExperiences() {
        return experienceRepository.findAll();
    }


    public Experience getExperienceById(Long expId) {
        return experienceRepository.findById(expId)
                .orElseThrow(() -> new RuntimeException("Experience not found with id: " + expId));
    }


    public Experience updateExperience(Long expId, Experience updatedExperience) {
        Experience existingExperience = experienceRepository.findById(expId)
                .orElseThrow(() -> new RuntimeException("Experience not found with id: " + expId));

        if (updatedExperience.getCompanyName() != null && !updatedExperience.getCompanyName().isEmpty()) {
            existingExperience.setCompanyName(updatedExperience.getCompanyName());
        }

        if (updatedExperience.getYearsOfExperience() != 0) { // assuming 0 means "not set"
            existingExperience.setYearsOfExperience(updatedExperience.getYearsOfExperience());
        }

        if (updatedExperience.getAddress() != null && !updatedExperience.getAddress().isEmpty()) {
            existingExperience.setAddress(updatedExperience.getAddress());
        }

        return experienceRepository.save(existingExperience);
    }


    public void deleteExperience(Long expId) {
        experienceRepository.deleteById(expId);
    }
}

