package com.mangala.venue.dto;

import com.mangala.venue.enums.VenueStatus;
import java.time.LocalDate;
import java.time.LocalDateTime;

public record VenueResponse(
    Long venueId,
    Long ownerId,
    Long categoryId,
    String categoryName,
    String name,
    String description,
    String city,
    String address,
    LocalDate establishedDate,
    String style,
    VenueStatus status,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
