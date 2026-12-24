package com.financialrisk.risk_platform.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int customerId;

    @NotBlank(message = "Customer name cannot be empty")
    private String name;

    @Min(value = 18, message = "Customer must be at least 18 years old")
    private int age;

    @Positive(message = "Annual income must be positive")
    private double annualIncome;

    @PositiveOrZero(message = "Existing loan cannot be negative")
    private double existingLoan;

    @NotNull(message = "Monthly debt payment is required")
    @PositiveOrZero(message = "Monthly debt payment cannot be negative")
    private Double monthlyDebtPayment;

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

    public Double getMonthlyDebtPayment() {
        return monthlyDebtPayment;
    }

    public void setMonthlyDebtPayment(Double monthlyDebtPayment) {
        this.monthlyDebtPayment = monthlyDebtPayment;
    }
}