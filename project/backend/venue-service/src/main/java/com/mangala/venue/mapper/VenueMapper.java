package com.mangala.venue.mapper;

import com.mangala.venue.dto.*;
import com.mangala.venue.entity.*;
import org.springframework.stereotype.Component;

@Component
public class VenueMapper {

    public Venue toEntity(
            VenueRequest request,
            VenueCategory category) {

        Venue venue = new Venue();

        venue.setOwnerId(request.ownerId());

        updateEntity(venue, request, category);

        return venue;
    }

    public void updateEntity(
            Venue venue,
            VenueRequest request,
            VenueCategory category) {

        venue.setCategory(category);
        venue.setName(request.name());
        venue.setDescription(request.description());
        venue.setCity(request.city());
        venue.setAddress(request.address());
        venue.setEstablishedDate(request.establishedDate());
        venue.setStyle(request.style());
    }

    public VenueResponse toResponse(Venue venue) {

        return new VenueResponse(
            venue.getVenueId(),
            venue.getOwnerId(),
            venue.getCategory().getCategoryId(),
            venue.getCategory().getCategoryName(),
            venue.getName(),
            venue.getDescription(),
            venue.getCity(),
            venue.getAddress(),
            venue.getEstablishedDate(),
            venue.getStyle(),
            venue.getStatus(),
            venue.getCreatedAt(),
            venue.getUpdatedAt()
        );
    }

    public VenueSpaceResponse toSpaceResponse(
            VenueSpace space) {

        return new VenueSpaceResponse(
            space.getSpaceId(),
            space.getSpaceName(),
            space.getSeatingCapacity(),
            space.getFloatingCapacity(),
            space.getBasePrice()
        );
    }
}
