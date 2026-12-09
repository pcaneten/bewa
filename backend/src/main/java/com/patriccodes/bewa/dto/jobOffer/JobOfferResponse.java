package com.patriccodes.bewa.dto.jobOffer;

import java.time.OffsetDateTime;

import com.patriccodes.bewa.entity.Company;

public record JobOfferResponse(
    Long id,
    Company company,
    String jobTitle,
    String jobUrl,
    String foundAt,
    String workMode,
    String city,
    String tasks,
    String requirements,
    String rawJobText,
    OffsetDateTime createdAt
) {}