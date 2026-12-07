package com.patriccodes.bewa.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.patriccodes.bewa.dto.CompanyRequest;
import com.patriccodes.bewa.dto.CompanyResponse;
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
        Company company = getCompanyorThrow(id);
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
        Company company = getCompanyorThrow(id);
        applyRequest(company, request);
        Company updatedCompany = companyRepository.save(company);
        return toResponse(updatedCompany);
    }

    @Transactional
    public void delete(Long id) {
        Company company = getCompanyorThrow(id);
        companyRepository.delete(company);
    }

    private Company getCompanyorThrow(Long id) {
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
