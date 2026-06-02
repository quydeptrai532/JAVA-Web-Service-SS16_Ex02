package com.example.ex02.controller;
import com.example.ex02.model.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    @GetMapping
    public List<Employee> getEmployees() {
        // Trả về danh sách 3 nhân viên khởi tạo sẵn
        return Arrays.asList(
                new Employee(1L, "Nguyễn Văn A", 15000000.0),
                new Employee(2L, "Trần Thị B", 18000000.0),
                new Employee(3L, "Lê Văn C", 20000000.0)
        );
    }
}