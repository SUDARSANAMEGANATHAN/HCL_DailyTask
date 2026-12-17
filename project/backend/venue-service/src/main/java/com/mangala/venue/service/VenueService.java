package com.mangala.venue.service;

import com.mangala.venue.entity.Venue;
import com.mangala.venue.enums.VenueStatus;
import com.mangala.venue.repository.VenueRepository;
import com.mangala.venue.exception.VenueNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class VenueService {

    private final VenueRepository venueRepository;

    // Constructor Dependency Injection
    public VenueService(VenueRepository venueRepository) {
        this.venueRepository = venueRepository;
    }

    // CREATE VENUE
    public Venue createVenue(Venue venue) {

        venue.setVenueId(null);
        venue.setStatus(VenueStatus.PENDING_APPROVAL);

        return venueRepository.save(venue);
    }

    // GET ALL VENUES
    @Transactional(readOnly = true)
    public List<Venue> getAllVenues() {

        return venueRepository.findAll();
    }

    // GET VENUE BY ID
    @Transactional(readOnly = true)
    public Venue getVenueById(Long id) {

        return venueRepository.findById(id)
                .orElseThrow(() ->
                    new VenueNotFoundException(id));
    }

    // UPDATE VENUE
    public Venue updateVenue(Long id, Venue updatedVenue) {

        Venue existingVenue = getVenueById(id);

        existingVenue.setName(updatedVenue.getName());
        existingVenue.setDescription(updatedVenue.getDescription());
        existingVenue.setCity(updatedVenue.getCity());
        existingVenue.setAddress(updatedVenue.getAddress());
        existingVenue.setEstablishedDate(
                updatedVenue.getEstablishedDate());
        existingVenue.setStyle(updatedVenue.getStyle());

        return venueRepository.save(existingVenue);
    }

    // DELETE VENUE
    public void deleteVenue(Long id) {

        Venue venue = getVenueById(id);

        venueRepository.delete(venue);
    }

    // SEARCH BY CITY
    @Transactional(readOnly = true)
    public List<Venue> searchByCity(String city) {

        return venueRepository.findByCityIgnoreCase(city);
    }

    // SEARCH BY NAME
    @Transactional(readOnly = true)
    public List<Venue> searchByName(String name) {

        return venueRepository
                .findByNameContainingIgnoreCase(name);
    }

    // GET VENUES BY OWNER
    @Transactional(readOnly = true)
    public List<Venue> getVenuesByOwner(Long ownerId) {

        return venueRepository.findByOwnerId(ownerId);
    }

    // GET VENUES BY STATUS
    @Transactional(readOnly = true)
    public List<Venue> getVenuesByStatus(VenueStatus status) {

        return venueRepository.findByStatus(status);
    }

}
