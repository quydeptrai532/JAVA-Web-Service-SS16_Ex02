package com.example.ex02.model;

public class Employee {
    private Long id;
    private String fullName;
    private Double salary;

    public Employee(Long id, String fullName, Double salary) {
        this.id = id;
        this.fullName = fullName;
        this.salary = salary;
    }

    // Getters
    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public Double getSalary() { return salary; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setSalary(Double salary) { this.salary = salary; }
}