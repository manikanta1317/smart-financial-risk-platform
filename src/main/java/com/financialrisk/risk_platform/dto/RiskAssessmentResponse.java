package com.financialrisk.risk_platform.dto;

public class RiskAssessmentResponse {

    private int customerId;
    private double dti;
    private String riskCategory;

    public RiskAssessmentResponse(int customerId, double dti,
                                  String riskCategory) {
        this.customerId = customerId;
        this.dti = dti;
        this.riskCategory = riskCategory;
    }

    public int getCustomerId() {
        return customerId;
    }

    public double getDti() {
        return dti;
    }

    public String getRiskCategory() {
        return riskCategory;
    }
}