package com.patriccodes.bewa.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// This class is used to represent the request body for any company-related operations, 
// such as creating or updating a company. 
// It contains fields that correspond to the properties of a company, 
// along with validation annotations to ensure that the input data meets certain criteria.

public record CompanyRequest (     
    
    @NotBlank(message = "Company name is required")
    @Size(max = 255, message = "Company name must not exceed 255 characters")
    String name,

    @Size(max = 500)
    String websiteUrl,

    @Size(max = 255)
    String street,

    @Size(max = 20)
    String postcode,

    @Size(max = 120)
    String city,

    @Size(max = 120)
    String industry,

    String summary,
    String extraJson) {}
