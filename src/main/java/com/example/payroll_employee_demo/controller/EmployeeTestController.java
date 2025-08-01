package com.example.payroll_employee_demo.controller;

import com.example.payroll_employee_demo.model.EmployeeTest;
import com.example.payroll_employee_demo.service.EmployeeTestService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeTestController {

    private final EmployeeTestService service;

    public EmployeeTestController(EmployeeTestService service) {
        this.service = service;
    }

    @GetMapping("/getAll")
    public List<EmployeeTest> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public EmployeeTest getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PostMapping("/create")
    public EmployeeTest create(@RequestBody EmployeeTest employee) {
        return service.save(employee);
    }

    @PutMapping("/update")
    public EmployeeTest update(@PathVariable Long id, @RequestBody EmployeeTest employee) {
        employee.setId(id);
        return service.save(employee);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}