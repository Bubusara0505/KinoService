package com.example.ServiceKino.controller;

import com.example.ServiceKino.demo.model.Employee;
import com.example.ServiceKino.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class HomeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @GetMapping("/test")
    public List<Employee> getEmployees() {
        return employeeRepository.findAll();
    }

    @GetMapping("/")
    @ResponseBody
    public String test() {
        return "Сервис работает!";
    }
/*
    // Главная админка
    @GetMapping
    public String adminDashboard(Model model) {
        model.addAttribute("employees", employees);
        model.addAttribute("employee", new oldEmployee());
        return "admin";
    }*/
/*
    // Сохранение нового сотрудника
    @PostMapping("/employees/save")
    public String saveEmployee(@ModelAttribute oldEmployee employee) {
        if (employee.getId() == null) {
            employee.setId((long) (employees.size() + 1));
            employees.add(employee);
        } else {
            // Редактирование существующего
            employees.stream().filter(e -> e.getId().equals(employee.getId()))
                    .findFirst()
                    .ifPresent(e -> { e.setName(employee.getName()); e.setPosition(employee.getPosition()); });
        }
        return "redirect:/admin";
    }

    // Удаление сотрудника
    @GetMapping("/employees/delete/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        employees.removeIf(e -> e.getId().equals(id));
        return "redirect:/admin";
    }*/
}

