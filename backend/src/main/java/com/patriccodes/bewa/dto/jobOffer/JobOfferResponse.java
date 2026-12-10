package com.patriccodes.bewa.dto.jobOffer;

import java.time.OffsetDateTime;

public record JobOfferResponse(
    Long id,
    Long companyId,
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