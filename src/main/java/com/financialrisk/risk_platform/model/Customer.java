package com.financialrisk.risk_platform.model;

public class Customer {

    private int customerId;
    private String name;
    private int age;
    private double annualIncome;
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