package com.mangala.venue.repository;

import com.mangala.venue.entity.VenueImage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VenueImageRepository
        extends JpaRepository<VenueImage, Long> {

    boolean existsByVenue_VenueId(Long venueId);
}
