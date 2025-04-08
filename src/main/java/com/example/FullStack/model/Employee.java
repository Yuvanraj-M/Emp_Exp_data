package com.example.FullStack.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "employee_registration")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long empId;
    private String name;
    private String email;
    private String mobileNumber;
    private String dateOfBirth;
    private String address;
    private int totalExperience;

    @OneToMany(mappedBy = "employee", cascade = CascadeType.ALL)
    private List<Experience> experiences;

    public Employee() {

    }

    public Employee(String name, String email, String mobileNumber, String dateOfBirth, String address, int totalExperience,List<Experience> experiences) {
        this.name = name;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.dateOfBirth = dateOfBirth;
        this.address = address;
        this.experiences = experiences;
        this.totalExperience=totalExperience;
    }


    public Long getEmpId() { return empId; }
    public void setEmpId(Long empId) { this.empId = empId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getMobileNumber() { return mobileNumber; }
    public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }

    public String getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(String dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public int getTotalExperience() {
        return totalExperience;
    }

    public void setTotalExperience(int totalExperience) {
        this.totalExperience = totalExperience;
    }

    public List<Experience> getExperiences() { return experiences; }
    public void setExperiences(List<Experience> experiences) {
        this.experiences = experiences;
        if (experiences != null) {
            for (Experience exp : experiences) {
                exp.setEmployee(this);
            }
        }
    }
}

