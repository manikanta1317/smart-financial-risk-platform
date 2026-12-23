package com.financialrisk.risk_platform.service;

import com.financialrisk.risk_platform.model.Customer;
import org.springframework.stereotype.Service;

@Service
public class RiskService {

    public double calculateDTI(Customer customer) {

        double monthlyIncome = customer.getAnnualIncome() / 12;

        double dti = (customer.getMonthlyDebtPayment() / monthlyIncome) * 100;

        return dti;
    }
    public String categorizeRisk(double dti) {

    if (dti <= 30) {
        return "Low Risk";
    } else if (dti <= 50) {
        return "Medium Risk";
    } else {
        return "High Risk";
    }
}
}