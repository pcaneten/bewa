package com.patriccodes.bewa.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.patriccodes.bewa.dto.jobOffer.JobOfferRequest;
import com.patriccodes.bewa.dto.jobOffer.JobOfferResponse;
import com.patriccodes.bewa.entity.Company;
import com.patriccodes.bewa.entity.JobOffer;
import com.patriccodes.bewa.repository.JobOfferRepository;

@Service   
@Transactional(readOnly = true)
public class JobOfferService {

    private final JobOfferRepository jobOfferRepository;

    public JobOfferService(JobOfferRepository jobOfferRepository) {
        this.jobOfferRepository = jobOfferRepository;
    }

    public List<JobOfferResponse> findAll() {
        return jobOfferRepository.findAll().stream()
            .map(this::toResponse)
            .toList();
    }

    public JobOfferResponse findById(Long id) {
        JobOffer jobOffer = getJobOfferorThrow(id);
        return toResponse(jobOffer);
    }

    @Transactional
    public JobOfferResponse create(JobOfferRequest request) {
        JobOffer jobOffer = new JobOffer();
        applyRequest(jobOffer, request);
        JobOffer savedJobOffer = jobOfferRepository.save(jobOffer);
        return toResponse(savedJobOffer);
    }

    @Transactional
    public JobOfferResponse update(Long id, JobOfferRequest request) {
        JobOffer jobOffer = getJobOfferorThrow(id);
        applyRequest(jobOffer, request);
        JobOffer updatedJobOffer = jobOfferRepository.save(jobOffer);
        return toResponse(updatedJobOffer);
    }

    @Transactional
    public JobOfferResponse patch(Long id, JobOfferRequest request) {
        JobOffer jobOfferToPatch = getJobOfferorThrow(id);
        if (request.jobTitle() != null) {
            String trimmedJobTitle = request.jobTitle().trim();
            if (trimmedJobTitle.isEmpty()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Job Title cannot be empty");
            }
            jobOfferToPatch.setJobTitle(trimmedJobTitle);
        }
        if (request.jobUrl() != null) {
            String trimmedJobUrl = request.jobUrl().trim();
            if (trimmedJobUrl.isEmpty()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Job URL cannot be empty");
            }
            jobOfferToPatch.setJobUrl(trimmedJobUrl);
        }

        if (request.foundAt() != null) {
            jobOfferToPatch.setFoundAt(request.foundAt());
        }
        if (request.workMode() != null) {
            jobOfferToPatch.setWorkMode(request.workMode());
        }
        if (request.city() != null) {
            jobOfferToPatch.setCity(request.city());
        }
        if (request.tasks() != null) {
            jobOfferToPatch.setTasks(request.tasks());
        }
        if (request.requirements() != null) {
            jobOfferToPatch.setRequirements(request.requirements());
        }
        if (request.rawJobText() != null) {
            jobOfferToPatch.setRawJobText(request.rawJobText());
        }

        JobOffer patchedJobOffer = jobOfferRepository.save(jobOfferToPatch);
        return toResponse(patchedJobOffer);
    }

    @Transactional
    public void delete(Long id) {
        JobOffer jobOffer = getJobOfferorThrow(id);
        jobOfferRepository.delete(jobOffer);
    }
    
    private JobOffer getJobOfferorThrow(Long id) {
        return jobOfferRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Job Offer not found with id: " + id));
    }


    private void applyRequest(JobOffer jobOffer, JobOfferRequest request) {
        jobOffer.setJobTitle(request.jobTitle().trim());
        jobOffer.setJobUrl(request.jobUrl());
        jobOffer.setFoundAt(request.foundAt());
        jobOffer.setWorkMode(request.workMode());
        jobOffer.setCity(request.city());
        jobOffer.setTasks(request.tasks());
        jobOffer.setRequirements(request.requirements());
        jobOffer.setRawJobText(request.rawJobText());
    }


    private JobOfferResponse toResponse(JobOffer jobOffer) {
        return new JobOfferResponse(
            jobOffer.getId(),
            jobOffer.getCompany(),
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
