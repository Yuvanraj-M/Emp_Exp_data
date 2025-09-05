package com.example.FullStack.contoller;

import com.example.FullStack.model.Employee;
import com.example.FullStack.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/employees")
@CrossOrigin("*")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/createEmployee")
    @CrossOrigin(origins="http://127.0.0.1:5500/")
    public Employee createEmployee(@RequestBody Employee employee) {
        return employeeService.saveEmployee(employee);
    }

    @GetMapping("/getAllEmployees")
    @CrossOrigin(origins="http://127.0.0.1:5500/")
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    @GetMapping("/getEmployeeById/{id}")
    @CrossOrigin(origins="http://127.0.0.1:5500/")
    public Employee getEmployeeById(@PathVariable Long id) {
        return employeeService.getEmployeeById(id);
    }
    @PutMapping("/updateEmployee/{id}")
    @CrossOrigin(origins="http://127.0.0.1:5500/")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee employee) {
        return employeeService.updateEmployee(id, employee);
    }


    @DeleteMapping("/deleteEmployee/{id}")
    @CrossOrigin(origins="http://127.0.0.1:5500/")
    public void deleteEmployee(@PathVariable Long id) {
        employeeService.deleteEmployee(id);
    }

    @GetMapping("/count")
    @CrossOrigin(origins="http://127.0.0.1:5500/")
    public int getEmployeeCount() {
        return employeeService.getTotalEmployeeCount();
    }
}
