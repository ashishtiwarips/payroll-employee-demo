package com.example.payroll_employee_demo.service;

import com.example.payroll_employee_demo.model.EmployeeTest;
import com.example.payroll_employee_demo.repository.EmployeeTestRepository;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;

@Service
public class EmployeeTestService {
    private final EmployeeTestRepository repository;

    public EmployeeTestService(EmployeeTestRepository repository) {
        this.repository = repository;
    }
    @Transactional
    public List<EmployeeTest> getAll() {
        return repository.findAll();
    }
    @Transactional
    public EmployeeTest getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Transactional
    public EmployeeTest save(EmployeeTest employee) {
        return repository.save(employee);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
