package com.mangala.venue.repository;

import com.mangala.venue.entity.VenueSpace;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VenueSpaceRepository
        extends JpaRepository<VenueSpace, Long> {

    boolean existsByVenue_VenueId(Long venueId);
}
