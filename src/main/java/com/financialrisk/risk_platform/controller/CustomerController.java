package com.financialrisk.risk_platform.controller;

import com.financialrisk.risk_platform.dto.RiskAssessmentResponse;
import com.financialrisk.risk_platform.model.Customer;
import com.financialrisk.risk_platform.repository.CustomerRepository;
import com.financialrisk.risk_platform.service.RiskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
public class CustomerController {

    private final RiskService riskService;
    private final CustomerRepository customerRepository;

    public CustomerController(RiskService riskService,
                              CustomerRepository customerRepository) {
        this.riskService = riskService;
        this.customerRepository = customerRepository;
    }

    @PostMapping("/api/customers")
    public RiskAssessmentResponse registerCustomer(
            @Valid @RequestBody Customer customer) {

        double dti = riskService.calculateDTI(customer);

        String riskCategory = riskService.categorizeRisk(dti);

        Customer savedCustomer = customerRepository.save(customer);

        return new RiskAssessmentResponse(
                savedCustomer.getCustomerId(),
                dti,
                riskCategory
        );
    }
}