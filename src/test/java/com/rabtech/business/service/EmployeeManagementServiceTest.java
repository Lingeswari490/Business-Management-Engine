package com.rabtech.business.service;

import com.rabtech.business.model.*;
import com.rabtech.business.exception.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeManagementServiceTest {

    private EmployeeManagementService service;

    @BeforeEach
    void setUp() {
        service = new EmployeeManagementService();
        service.addDepartment(new Department("D1", "IT"));
        service.addDepartment(new Department("D2", "HR"));
    }

    @Test
    void shouldAddEmployeeSuccessfully() throws Exception {
        Employee employee = new FullTimeEmployee("E1", "Ravi", 50000);

        service.addEmployee(employee, "D1");

        assertEquals(1, service.getAllEmployees().size());
        assertEquals("Ravi", service.findEmployeeById("E1").getName());
    }

    @Test
    void shouldRejectDuplicateEmployeeId() {
        Employee first = new FullTimeEmployee("E1", "Ravi", 50000);
        Employee second = new ContractEmployee("E1", "Kiran", 30000);

        service.addEmployee(first, "D1");

        assertThrows(DuplicateEmployeeException.class,
                () -> service.addEmployee(second, "D1"));
    }

    @Test
    void shouldRejectInvalidSalary() {
        Employee employee = new FullTimeEmployee("E2", "Ravi", -1000);

        assertThrows(InvalidEmployeeException.class,
                () -> service.addEmployee(employee, "D1"));
    }

    @Test
    void shouldSortEmployeesBySalary() {
        service.addEmployee(
                new FullTimeEmployee("E1", "Ravi", 50000), "D1");
        service.addEmployee(
                new ContractEmployee("E2", "Kiran", 30000), "D2");

        List<Employee> sorted = service.sortEmployeesBySalary();

        assertEquals("E2", sorted.get(0).getId());
        assertEquals("E1", sorted.get(1).getId());
    }

    @Test
    void shouldFilterEmployeesByMinimumSalary() {
        service.addEmployee(
                new FullTimeEmployee("E1", "Ravi", 50000), "D1");
        service.addEmployee(
                new ContractEmployee("E2", "Kiran", 30000), "D2");

        List<Employee> result =
                service.filterEmployeesByMinimumSalary(40000);

        assertEquals(1, result.size());
        assertEquals("E1", result.get(0).getId());
    }

    @Test
    void shouldFilterEmployeesByDepartment() {
        service.addEmployee(
                new FullTimeEmployee("E1", "Ravi", 50000), "D1");
        service.addEmployee(
                new ContractEmployee("E2", "Kiran", 30000), "D2");

        List<Employee> result =
                service.filterEmployeesByDepartment("D1");

        assertEquals(1, result.size());
        assertEquals("E1", result.get(0).getId());
    }

    @Test
    void shouldThrowExceptionWhenEmployeeNotFound() {
        assertThrows(EmployeeNotFoundException.class,
                () -> service.findEmployeeById("E99"));
    }

    @Test
    void shouldRemoveEmployeeSuccessfully() throws Exception {
        service.addEmployee(
                new FullTimeEmployee("E1", "Ravi", 50000), "D1");

        service.removeEmployee("E1");

        assertTrue(service.getAllEmployees().isEmpty());
    }
}
