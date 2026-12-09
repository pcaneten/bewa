package com.patriccodes.bewa.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.patriccodes.bewa.entity.JobOffer;


public interface JobOfferRepository extends JpaRepository<JobOffer, Long> {
    // Custom query methods can be defined here if needed

}
