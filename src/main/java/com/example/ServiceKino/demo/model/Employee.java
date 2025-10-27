package com.example.ServiceKino.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "employees")
public class Employee {

    public Long getEmployee_id() {
        return employee_id;
    }

    public void setEmployee_id(Long employee_id) {
        this.employee_id = employee_id;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long employee_id;

    //private String name;
    //private String position;

    // Конструкторы
    public Employee() {}
/*
    public Employee(String name, String position) {
        this.name = name;
        this.position = position;
    }*/

    /*
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }*/
}
