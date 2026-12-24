package com.financialrisk.risk_platform.repository;

import com.financialrisk.risk_platform.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}