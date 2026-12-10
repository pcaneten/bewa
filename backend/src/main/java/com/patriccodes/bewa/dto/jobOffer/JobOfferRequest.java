package com.patriccodes.bewa.dto.jobOffer;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// This class is used to represent the request body for any job offer-related operations, 
// such as creating or updating a job offer.
// It contains fields that correspond to the properties of a job offer,
// along with validation annotations to ensure that the input data meets certain criteria.

public record JobOfferRequest(

    @NotNull(message = "Company ID is required")
    Long companyId,

    @NotBlank(message = "Job Title is required")
    @Size(max = 500, message = "Job Title must not exceed 500 characters")
    String jobTitle,

    @Size(max = 500, message = "Job URL must not exceed 500 characters")
    String jobUrl,

    @Size(max = 255, message = "Found At must not exceed 255 characters")
    String foundAt,

    @Size(max = 50, message = "Work Mode must not exceed 50 characters")
    String workMode,

    @Size(max = 120, message = "City must not exceed 120 characters")
    String city,

    String tasks,
    String requirements,
    String rawJobText
    
) {}
