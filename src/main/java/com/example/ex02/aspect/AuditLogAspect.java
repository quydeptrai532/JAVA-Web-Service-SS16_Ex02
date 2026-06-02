package com.example.ex02.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Aspect
@Component
public class AuditLogAspect {

    // Pointcut hướng trực tiếp tới phương thức getEmployees() trong EmployeeController
    @After("execution(* com.example.ex01.controller.EmployeeController.getEmployees(..))")
    public void logEmployeeAccess(JoinPoint joinPoint) {
        // 1. Lấy tên phương thức đang được thực thi
        String methodName = joinPoint.getSignature().getName();

        // 2. Trích xuất thông tin người dùng hiện tại từ SecurityContextHolder
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = "Anonymous"; // Mặc định nếu chưa xác thực hoặc truy cập ẩn danh

        if (authentication != null && authentication.isAuthenticated()) {
            username = authentication.getName();
        }

        // 3. Lấy thời gian hệ thống hiện tại và định dạng lại
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");
        String formattedTime = now.format(formatter);

        // 4. In kết quả Audit Log ra hệ thống Console
        System.out.println(String.format("[AUDIT LOG] Tài khoản '%s' đã gọi hàm '%s' vào lúc %s",
                username, methodName, formattedTime));
    }
}