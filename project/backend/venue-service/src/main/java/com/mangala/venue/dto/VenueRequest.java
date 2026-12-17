package com.mangala.venue.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record VenueRequest(

    @NotNull(message = "Owner ID is required")
    @Positive
    Long ownerId,

    @NotNull(message = "Category ID is required")
    @Positive
    Long categoryId,

    @NotBlank(message = "Venue name is required")
    @Size(max = 150)
    String name,

    String description,

    @NotBlank(message = "City is required")
    @Size(max = 100)
    String city,

    @NotBlank(message = "Address is required")
    @Size(max = 500)
    String address,

    @PastOrPresent
    LocalDate establishedDate,

    @Size(max = 50)
    String style

) {}
