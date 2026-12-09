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

import com.patriccodes.bewa.dto.company.CompanyPatchRequest;
import com.patriccodes.bewa.dto.company.CompanyRequest;
import com.patriccodes.bewa.dto.company.CompanyResponse;
import com.patriccodes.bewa.service.CompanyService;

import jakarta.validation.Valid;


@RestController
@RequestMapping ("/api/companies")
public class CompanyController {

    private final CompanyService companyService;

    public CompanyController(CompanyService companyService) {
        this.companyService = companyService;
    }

    @GetMapping
    public ResponseEntity<List<CompanyResponse>>getAllCompanies() {
        return ResponseEntity.ok(companyService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompanyResponse> getCompanyById(@PathVariable Long id) {
        return ResponseEntity.ok(companyService.findById(id));
    }

    @PostMapping
    public ResponseEntity<CompanyResponse> createCompany(@Valid @RequestBody CompanyRequest request) {
        CompanyResponse createdCompany = companyService.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(createdCompany.id())
                .toUri();
        return ResponseEntity.created(location).body(createdCompany);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompanyResponse> updateCompany(
                @PathVariable Long id, 
                @Valid @RequestBody CompanyRequest request) {
        return ResponseEntity.ok(companyService.update(id, request));
    }

    @PatchMapping ("/{id}")
    public ResponseEntity<CompanyResponse> patchCompany(
                @PathVariable Long id, 
                @RequestBody CompanyPatchRequest request) {
        return ResponseEntity.ok(companyService.patch(id, request));
    }

    @DeleteMapping ("/{id}")
    public ResponseEntity<Void> deleteCompany(@PathVariable Long id) {
        companyService.delete(id);
        return ResponseEntity.noContent().build();
    }
      

}
