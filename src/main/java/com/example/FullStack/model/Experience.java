package com.example.FullStack.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "experience")
public class Experience {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long expId;
    private String companyName;
    private int yearsOfExperience;
    private String address;
    @ManyToOne
    @JoinColumn(name = "emp_id")
    @JsonIgnore
    private Employee employee;

    public Experience() {}

    public Experience(String companyName, int yearsOfExperience, String address, Employee employee) {
        this.companyName = companyName;
        this.yearsOfExperience = yearsOfExperience;
        this.address = address;
        this.employee = employee;
    }


    public Long getExpId() { return expId; }
    public void setExpId(Long expId) { this.expId = expId; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public int getYearsOfExperience() { return yearsOfExperience; }
    public void setYearsOfExperience(int yearsOfExperience) { this.yearsOfExperience = yearsOfExperience; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }
}

