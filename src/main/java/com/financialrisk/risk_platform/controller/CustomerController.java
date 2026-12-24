package com.financialrisk.risk_platform.controller;
import java.util.List;
import com.financialrisk.risk_platform.dto.RiskAssessmentResponse;
import com.financialrisk.risk_platform.model.Customer;
import com.financialrisk.risk_platform.repository.CustomerRepository;
import com.financialrisk.risk_platform.service.RiskService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.server.ResponseStatusException;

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
    @GetMapping("/api/customers")
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
    @GetMapping("/api/customers/{id}")
    public Customer getCustomerById(@PathVariable int id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer not found with ID: " + id
                ));
    }
    @PutMapping("/api/customers/{id}")
public Customer updateCustomer(
        @PathVariable int id,
        @Valid @RequestBody Customer updatedCustomer) {

    Customer existingCustomer = customerRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Customer not found with ID: " + id
            ));

    existingCustomer.setName(updatedCustomer.getName());
    existingCustomer.setAge(updatedCustomer.getAge());
    existingCustomer.setAnnualIncome(updatedCustomer.getAnnualIncome());
    existingCustomer.setExistingLoan(updatedCustomer.getExistingLoan());
    existingCustomer.setMonthlyDebtPayment(
            updatedCustomer.getMonthlyDebtPayment()
    );

    return customerRepository.save(existingCustomer);
}
@DeleteMapping("/api/customers/{id}")
public ResponseEntity<Void> deleteCustomer(@PathVariable int id) {

    Customer customer = customerRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Customer not found with ID: " + id
            ));

    customerRepository.delete(customer);

    return ResponseEntity.noContent().build();
}
}