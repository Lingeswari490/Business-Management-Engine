package com.rabtech.business.model;

public class FullTimeEmployee extends Employee {

    public FullTimeEmployee(String id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    public String getRole() {
        return "Full-Time Employee";
    }

    public double calculateBonus() {
        return getSalary() * 0.10;
    }
}
