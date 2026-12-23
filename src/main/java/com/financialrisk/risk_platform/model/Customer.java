package com.financialrisk.risk_platform.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;

public class Customer {

    private int customerId;
    @NotBlank(message = "Customer name cannot be empty")
    private String name;
    @Min(value = 18, message = "Customer must be at least 18 years old")
    private int age;
    @PositiveOrZero(message = "Annual income cannot be negative")
    private double annualIncome;
    @PositiveOrZero(message = "Existing loan cannot be negative")
    private double existingLoan;

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getAnnualIncome() {
        return annualIncome;
    }

    public void setAnnualIncome(double annualIncome) {
        this.annualIncome = annualIncome;
    }

    public double getExistingLoan() {
        return existingLoan;
    }

    public void setExistingLoan(double existingLoan) {
        this.existingLoan = existingLoan;
    }
}