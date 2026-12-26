package com.rabtech.business.model;

public record Department(String id, String name) {

    public Department {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Department ID cannot be empty");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Department name cannot be empty");
        }
    }
}
