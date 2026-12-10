package com.patriccodes.bewa.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.patriccodes.bewa.dto.jobOffer.JobOfferPatchRequest;
import com.patriccodes.bewa.dto.jobOffer.JobOfferRequest;
import com.patriccodes.bewa.dto.jobOffer.JobOfferResponse;
import com.patriccodes.bewa.service.JobOfferService;

import jakarta.validation.Valid;




@RestController
@RequestMapping("/api/job-offers")
public class JobOfferController {

    private final JobOfferService jobOfferService;

    public JobOfferController(JobOfferService jobOfferService) {
        this.jobOfferService = jobOfferService;
    }
    
    @GetMapping
    public ResponseEntity<List<JobOfferResponse>> getAllJobOffers() {
        return ResponseEntity.ok(jobOfferService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JobOfferResponse> getJobOfferById(@PathVariable Long id) {
        return ResponseEntity.ok(jobOfferService.findById(id));
    }

    @PostMapping
    public ResponseEntity<JobOfferResponse> createJobOffer(@Valid @RequestBody JobOfferRequest request) {
        JobOfferResponse createdJobOffer = jobOfferService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdJobOffer.id())
                .toUri();
        return ResponseEntity.created(location).body(createdJobOffer);
    }

    @PutMapping("/{id}")
    public ResponseEntity<JobOfferResponse> updateJobOffer(
                @PathVariable Long id, 
                @Valid @RequestBody JobOfferRequest request) {
        return ResponseEntity.ok(jobOfferService.update(id, request));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<JobOfferResponse> patchJobOffer(
                @PathVariable Long id, 
                @Valid @RequestBody JobOfferPatchRequest request) {
        return ResponseEntity.ok(jobOfferService.patch(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJobOffer(@PathVariable Long id) {
        jobOfferService.delete(id);
        return ResponseEntity.noContent().build();
    }   

}
