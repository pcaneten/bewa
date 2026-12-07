package com.patriccodes.bewa.dto;

import java.time.OffsetDateTime;

public record CompanyResponse(
    Long id,
    String name,
    String websiteUrl,
    String street,
    String postcode,
    String city,
    String industry,
    String summary,
    String extraJson,
    OffsetDateTime createdAt
) {}
