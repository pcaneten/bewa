package com.patriccodes.bewa.dto.company;

import java.time.OffsetDateTime;

// DTO class for sending company information in response to client requests.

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
