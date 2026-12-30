package com.mangala.venue.repository;

import com.mangala.venue.entity.Venue;
import com.mangala.venue.enums.VenueStatus;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VenueRepository
        extends JpaRepository<Venue, Long> {

    @Override
    @EntityGraph(attributePaths = "category")
    Page<Venue> findAll(Pageable pageable);

    @EntityGraph(attributePaths = "category")
    Page<Venue> findByCity(
        String city, Pageable pageable);

    @EntityGraph(attributePaths = "category")
    Page<Venue> findByOwnerId(
        Long ownerId, Pageable pageable);

    @EntityGraph(attributePaths = "category")
    Page<Venue> findByStatus(
        VenueStatus status, Pageable pageable);

    @EntityGraph(attributePaths = "category")
    Page<Venue> findByNameContainingIgnoreCase(
        String name, Pageable pageable);
}
