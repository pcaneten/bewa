package com.patriccodes.bewa.service;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.patriccodes.bewa.dto.company.CompanyPatchRequest;
import com.patriccodes.bewa.dto.company.CompanyRequest;
import com.patriccodes.bewa.dto.company.CompanyResponse;
import com.patriccodes.bewa.entity.Company;
import com.patriccodes.bewa.repository.CompanyRepository;

@Service   
@Transactional(readOnly = true)
public class CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    public List<CompanyResponse> findAll() {
        return companyRepository.findAll().stream()
            .map(this::toResponse)
            .toList();
    }

    public CompanyResponse findById(Long id) {
        Company company = getCompanyOrThrow(id);
        return toResponse(company);
    }

    @Transactional
    public CompanyResponse create(CompanyRequest request) {
        Company company = new Company();
        applyRequest(company, request);
        Company savedCompany = companyRepository.save(company);
        return toResponse(savedCompany);
    }

    @Transactional
    public CompanyResponse update(Long id, CompanyRequest request) {
        Company company = getCompanyOrThrow(id);
        applyRequest(company, request);
        Company updatedCompany = companyRepository.save(company);
        return toResponse(updatedCompany);
    }

    @Transactional
    public CompanyResponse patch(Long id, CompanyPatchRequest request) {
        Company companyToPatch = getCompanyOrThrow(id);
        if (request.name() != null) {
            String trimmedName = request.name().trim();
            if (trimmedName.isEmpty()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Company name cannot be empty");
            }
            companyToPatch.setName(trimmedName);
        }
        if (request.websiteUrl() != null) {
            companyToPatch.setWebsiteUrl(request.websiteUrl());
        }
        if (request.street() != null) {
            companyToPatch.setStreet(request.street());
        }
        if (request.postcode() != null) {
            companyToPatch.setPostcode(request.postcode());
        }
        if (request.city() != null) {
            companyToPatch.setCity(request.city());
        }
        if (request.industry() != null) {
            companyToPatch.setIndustry(request.industry());
        }
        if (request.summary() != null) {
            companyToPatch.setSummary(request.summary());
        }
        if (request.extraJson() != null) {
            companyToPatch.setExtraJson(request.extraJson());
        }
        Company updatedCompany = companyRepository.save(companyToPatch);
        return toResponse(updatedCompany);
    }
    
    @Transactional
    public void delete(Long id) {
        Company company = getCompanyOrThrow(id);
        try {
            companyRepository.delete(company);
            companyRepository.flush(); // Ensure the delete operation is executed immediately
        } catch (DataIntegrityViolationException ex) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, 
                "Cannot delete company with id " + id + " because it is referenced by existing job offers");
        }
    }  

    private Company getCompanyOrThrow(Long id) {
        return companyRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Company not found with id: " + id));
    }


    private void applyRequest(Company company, CompanyRequest request) {
        company.setName(request.name().trim());
        company.setWebsiteUrl(request.websiteUrl());
        company.setStreet(request.street());
        company.setPostcode(request.postcode());
        company.setCity(request.city());
        company.setIndustry(request.industry());
        company.setSummary(request.summary());
        company.setExtraJson(request.extraJson());
    }


    private CompanyResponse toResponse(Company company) {
        return new CompanyResponse(
            company.getId(),
            company.getName(),
            company.getWebsiteUrl(),
            company.getStreet(),
            company.getPostcode(),
            company.getCity(),
            company.getIndustry(),
            company.getSummary(),
            company.getExtraJson(),
            company.getCreatedAt()
        );
    }


}