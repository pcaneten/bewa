package com.patriccodes.bewa.dto.jobOffer;

import jakarta.validation.constraints.Size;

// DTO class for sending job offer information in response to client requests.
// This class allows for partial updates to a job offer's information, where fields can be left null if they are not being updated.
// It includes validation annotations to ensure that the input data meets certain criteria, similar to the JobOfferRequest class.

public record JobOfferPatchRequest(

    Long companyId,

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
