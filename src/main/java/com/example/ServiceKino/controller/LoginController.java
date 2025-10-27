package com.example.ServiceKino.controller;

import com.example.ServiceKino.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class LoginController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @GetMapping("/test")
    @ResponseBody
    public List<com.example.ServiceKino.demo.model.Employee> getEmployees() {
        return employeeRepository.findAll();
    }

    @GetMapping("/")
    @ResponseBody
    public String test() {
        return "Сервис работает!";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login"; // возвращает login.html
    }

    @GetMapping("/dashboard")
    public String adminDashboard( ) {
        return "admin";
    }
}
