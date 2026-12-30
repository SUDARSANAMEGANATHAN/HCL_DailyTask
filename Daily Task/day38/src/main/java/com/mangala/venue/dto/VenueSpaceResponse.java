package com.mangala.venue.dto;

import java.math.BigDecimal;

public record VenueSpaceResponse(
    Long spaceId,
    String spaceName,
    Integer seatingCapacity,
    Integer floatingCapacity,
    BigDecimal basePrice
) {}
