package com.patriccodes.bewa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.patriccodes.bewa.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {
    // Custom query methods can be defined here if needed

}
