package com.example.payroll_employee_demo.model;

import javax.persistence.*;

import lombok.*;

@Entity
@Table(name = "employeetest")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EmployeeTest {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    private String name;
    private String email;
    private String position;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }
}
