package com.rabtech.business.model;

public class ContractEmployee extends Employee {

    public ContractEmployee(String id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    public String getRole() {
        return "Contract Employee";
    }

    public double calculateBonus() {
        return getSalary() * 0.05;
    }
}
