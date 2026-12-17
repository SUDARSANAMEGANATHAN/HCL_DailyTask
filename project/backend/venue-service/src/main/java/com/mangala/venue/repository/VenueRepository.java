package com.mangala.venue.repository;

import com.mangala.venue.entity.Venue;
import com.mangala.venue.enums.VenueStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VenueRepository extends JpaRepository<Venue, Long> {

    List<Venue> findByCityIgnoreCase(String city);

    List<Venue> findByOwnerId(Long ownerId);

    List<Venue> findByStatus(VenueStatus status);

    List<Venue> findByNameContainingIgnoreCase(String name);

}
