package com.rabtech.business.service;

import com.rabtech.business.model.Employee;
import com.rabtech.business.model.Department;
import com.rabtech.business.exception.InvalidEmployeeException;
import com.rabtech.business.exception.DuplicateEmployeeException;
import com.rabtech.business.exception.EmployeeNotFoundException;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeManagementService {

    private final List<Employee> employees = new ArrayList<>();
    private final Set<String> employeeIds = new HashSet<>();
    private final Map<String, Department> departments = new HashMap<>();
    private final Map<String, String> employeeDepartments = new HashMap<>();

    public void addDepartment(Department department) {
        departments.put(department.id(), department);
    }

    public void addEmployee(Employee employee, String departmentId) {

        if (employee == null || employee.getId() == null
                || employee.getId().isBlank()
                || employee.getName() == null
                || employee.getName().isBlank()
                || employee.getSalary() <= 0) {
            throw new InvalidEmployeeException("Invalid employee details");
        }

        if (employeeIds.contains(employee.getId())) {
            throw new DuplicateEmployeeException("Employee ID already exists");
        }

        if (!departments.containsKey(departmentId)) {
            throw new IllegalArgumentException("Department does not exist");
        }

        employees.add(employee);
        employeeIds.add(employee.getId());
        employeeDepartments.put(employee.getId(), departmentId);
    }

    public void removeEmployee(String id) throws EmployeeNotFoundException {

        Employee employee = findEmployeeById(id);

        employees.remove(employee);
        employeeIds.remove(id);
        employeeDepartments.remove(id);
    }

    public Employee findEmployeeById(String id)
            throws EmployeeNotFoundException {

        return employees.stream()
                .filter(employee -> employee.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new EmployeeNotFoundException("Employee not found: " + id));
    }

    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees);
    }

    public List<Employee> sortEmployeesBySalary() {
        return employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .collect(Collectors.toList());
    }

    public List<Employee> filterEmployeesByMinimumSalary(double minimumSalary) {
        return employees.stream()
                .filter(employee -> employee.getSalary() >= minimumSalary)
                .collect(Collectors.toList());
    }

    public List<Employee> filterEmployeesByDepartment(String departmentId) {
        return employees.stream()
                .filter(employee ->
                        departmentId.equals(employeeDepartments.get(employee.getId())))
                .collect(Collectors.toList());
    }

    public Map<String, Department> getAllDepartments() {
        return new HashMap<>(departments);
    }
}
