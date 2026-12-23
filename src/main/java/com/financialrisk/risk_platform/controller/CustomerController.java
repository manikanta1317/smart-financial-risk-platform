package com.financialrisk.risk_platform.controller;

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

    @GetMapping("/api/risk")
    public String getRisk() {
        return riskService.calculateRisk();
    }

    @PostMapping("/api/customers")
    public String registerCustomer(@Valid @RequestBody Customer customer) {

        return "Customer " + customer.getName() + " received successfully!";
    }
}