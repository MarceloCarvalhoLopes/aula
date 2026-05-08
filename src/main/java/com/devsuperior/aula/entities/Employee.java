package com.devsuperior.aula.entities;

public class Employee {

    // Attributes
    private String name;
    private double grossSalary;

    // Empty constructor
    public Employee() {
    }

    // Constructor with parameters
    public Employee(String name, double grossSalary) {
        this.name = name;
        this.grossSalary = grossSalary;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter for name
    public void setName(String name) {
        this.name = name;
    }

    // Getter for grossSalary
    public double getGrossSalary() {
        return grossSalary;
    }

    // Setter for grossSalary
    public void setGrossSalary(double grossSalary) {
        this.grossSalary = grossSalary;
    }
}