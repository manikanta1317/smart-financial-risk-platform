package com.financialrisk.risk_platform.controller;

import com.financialrisk.risk_platform.dto.RiskAssessmentResponse;
import com.financialrisk.risk_platform.model.Customer;
import com.financialrisk.risk_platform.service.RiskService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
public class CustomerController {

    private final RiskService riskService;

    public CustomerController(RiskService riskService) {
        this.riskService = riskService;
    }

    @PostMapping("/api/customers")
    public RiskAssessmentResponse registerCustomer(
            @Valid @RequestBody Customer customer) {

        double dti = riskService.calculateDTI(customer);

        String riskCategory = riskService.categorizeRisk(dti);

        return new RiskAssessmentResponse(
                customer.getCustomerId(),
                dti,
                riskCategory
        );
    }
}