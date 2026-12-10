package com.patriccodes.bewa.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.patriccodes.bewa.dto.jobOffer.JobOfferPatchRequest;
import com.patriccodes.bewa.dto.jobOffer.JobOfferRequest;
import com.patriccodes.bewa.dto.jobOffer.JobOfferResponse;
import com.patriccodes.bewa.entity.Company;
import com.patriccodes.bewa.entity.JobOffer;
import com.patriccodes.bewa.repository.CompanyRepository;
import com.patriccodes.bewa.repository.JobOfferRepository;
import com.patriccodes.bewa.util.StringNormalizer;

@Service   
@Transactional(readOnly = true)
public class JobOfferService {

    private final JobOfferRepository jobOfferRepository;
    private final CompanyRepository companyRepository;

    public JobOfferService(JobOfferRepository jobOfferRepository, CompanyRepository companyRepository) {
        this.jobOfferRepository = jobOfferRepository;
        this.companyRepository = companyRepository;
    }

    public List<JobOfferResponse> findAll() {
        return jobOfferRepository.findAll().stream()
            .map(this::toResponse)
            .toList();
    }

    public JobOfferResponse findById(Long id) {
        JobOffer jobOffer = getJobOfferOrThrow(id);
        return toResponse(jobOffer);
    }

    @Transactional
    public JobOfferResponse create(JobOfferRequest request) {
        Company company = getCompanyOrThrow(request.companyId());
        JobOffer jobOffer = new JobOffer();
        applyRequest(jobOffer, company, request);
        JobOffer savedJobOffer = jobOfferRepository.save(jobOffer);
        return toResponse(savedJobOffer);
    }

    @Transactional
    public JobOfferResponse update(Long id, JobOfferRequest request) {
        JobOffer jobOffer = getJobOfferOrThrow(id);
        Company company = getCompanyOrThrow(request.companyId());
        applyRequest(jobOffer, company, request);
        JobOffer updatedJobOffer = jobOfferRepository.save(jobOffer);
        return toResponse(updatedJobOffer);
    }

    @Transactional
    public JobOfferResponse patch(Long id, JobOfferPatchRequest request) {

        JobOffer jobOfferToPatch = getJobOfferOrThrow(id);

        if (request.companyId() != null) {
            Company company = getCompanyOrThrow(request.companyId());
            jobOfferToPatch.setCompany(company);
        }

        if (request.jobTitle() != null) {
            String trimmedJobTitle = request.jobTitle().trim();
            if (trimmedJobTitle.isEmpty()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Job Title cannot be empty");
            }
            jobOfferToPatch.setJobTitle(trimmedJobTitle);
        }

        // String normalization and trimming for other fields
        // Empty strings are treated as null, and leading/trailing whitespace is removed

        String normalizedJobUrl = StringNormalizer.trimToNull(request.jobUrl());
        if (normalizedJobUrl != null) {
            jobOfferToPatch.setJobUrl(normalizedJobUrl);
        }

        String normalizedFoundAt = StringNormalizer.trimToNull(request.foundAt());
        if (normalizedFoundAt != null) {   
            jobOfferToPatch.setFoundAt(normalizedFoundAt);
        }
        
        String normalizedWorkMode = StringNormalizer.trimToNull(request.workMode());
        if (normalizedWorkMode != null) {
            jobOfferToPatch.setWorkMode(normalizedWorkMode);
        }

        String normalizedCity = StringNormalizer.trimToNull(request.city());
        if (normalizedCity != null) {
            jobOfferToPatch.setCity(normalizedCity);
        }

        String normalizedTasks = StringNormalizer.trimToNull(request.tasks());
        if (normalizedTasks != null) {
            jobOfferToPatch.setTasks(normalizedTasks);
        }

        String normalizedRequirements = StringNormalizer.trimToNull(request.requirements());
        if (normalizedRequirements != null) {
            jobOfferToPatch.setRequirements(normalizedRequirements);
        }

        String normalizedRawJobText = StringNormalizer.trimToNull(request.rawJobText());
        if (normalizedRawJobText != null) {
            jobOfferToPatch.setRawJobText(normalizedRawJobText);
        }

        JobOffer patchedJobOffer = jobOfferRepository.save(jobOfferToPatch);
        return toResponse(patchedJobOffer);
    }

    @Transactional
    public void delete(Long id) {
        JobOffer jobOffer = getJobOfferOrThrow(id);
        try {
            jobOfferRepository.delete(jobOffer);
            jobOfferRepository.flush(); // Ensure the delete operation is executed immediately
        } catch (DataIntegrityViolationException ex) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, 
                "Cannot delete job offer with id " + id + " because it is referenced by existing applications");
        }
    }
    
    private JobOffer getJobOfferOrThrow(Long id) {
        return jobOfferRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Job Offer not found with id: " + id));
    }

    private Company getCompanyOrThrow(Long companyId) {
        return companyRepository.findById(companyId)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Company not found with id: " + companyId));
    }


    private void applyRequest(JobOffer jobOffer, Company company, JobOfferRequest request) {
        String normalizedUrl = request.jobUrl() == null ? null : request.jobUrl().trim();
        if (normalizedUrl != null && normalizedUrl.isEmpty()) {
            normalizedUrl = null; // Treat empty string as null
        }
        jobOffer.setCompany(company);
        jobOffer.setJobTitle(request.jobTitle().trim());
        jobOffer.setJobUrl(normalizedUrl);
        jobOffer.setFoundAt(request.foundAt() == null ? null : request.foundAt().trim());
        jobOffer.setWorkMode(request.workMode() == null ? null : request.workMode().trim());
        jobOffer.setCity(request.city() == null ? null : request.city().trim());
        jobOffer.setTasks(request.tasks());
        jobOffer.setRequirements(request.requirements());
        jobOffer.setRawJobText(request.rawJobText());
    }


    private JobOfferResponse toResponse(JobOffer jobOffer) {
        return new JobOfferResponse(
            jobOffer.getId(),
            jobOffer.getCompany().getId(),
            jobOffer.getJobTitle(),
            jobOffer.getJobUrl(),
            jobOffer.getFoundAt(),
            jobOffer.getWorkMode(),
            jobOffer.getCity(),
            jobOffer.getTasks(),
            jobOffer.getRequirements(),
            jobOffer.getRawJobText(),
            jobOffer.getCreatedAt()
        );
    }
}
