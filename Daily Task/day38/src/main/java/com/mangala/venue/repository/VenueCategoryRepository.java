package com.mangala.venue.repository;

import com.mangala.venue.entity.VenueCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VenueCategoryRepository
        extends JpaRepository<VenueCategory, Long> {
}
