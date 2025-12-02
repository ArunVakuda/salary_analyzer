package com.employee.analyzer;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Employee {
    private final int id;
    private final String firstName;
    private final String lastName;
    private final double salary;
    private final Integer managerId;
    private final List<Employee> directReports = new ArrayList<>();

    public Employee(int id, String firstName, String lastName, double salary, Integer managerId) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.salary = salary;
        this.managerId = managerId;
    }

    public int getId() { return id; }
    public String getName() { return firstName + " " + lastName; }
    public double getSalary() { return salary; }
    public Integer getManagerId() { return managerId; }
    public List<Employee> getDirectReports() { return Collections.unmodifiableList(directReports); }
    
    public void addDirectReports(Employee directReport) {
    	directReports.add(directReport);
    }
}

