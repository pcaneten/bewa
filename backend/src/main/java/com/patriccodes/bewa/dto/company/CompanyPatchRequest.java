package com.patriccodes.bewa.dto.company;

import jakarta.validation.constraints.Size;

// DTO class for handling PATCH requests to update company information, 
// and avoid connict with the CompanyRequest class and its validation constraints (NotBlank). 
// This class allows for partial updates to a company's information, where fields can be left null if they are not being updated. 
// It includes validation annotations to ensure that the input data meets certain criteria, similar to the CompanyRequest class.

public record CompanyPatchRequest(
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
    String extraJson
) {}
