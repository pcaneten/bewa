package com.patriccodes.bewa.dto.company;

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

    @Size(max = 500, message = "Company description must not exceed 500 characters")
    String websiteUrl,

    @Size(max = 255, message = "Street must not exceed 255 characters")
    String street,

    @Size(max = 20, message = "Postcode must not exceed 20 characters")
    String postcode,

    @Size(max = 120, message = "City must not exceed 120 characters")
    String city,

    @Size(max = 120, message = "Industry must not exceed 120 characters")
    String industry,

    String summary,
    String extraJson) {}
