package com.mangala.venue.controller;

import com.mangala.venue.dto.VenueRequest;
import com.mangala.venue.entity.Venue;
import com.mangala.venue.enums.VenueStatus;
import com.mangala.venue.service.VenueService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/venues")
public class VenueController {

    private final VenueService venueService;

    public VenueController(VenueService venueService) {
        this.venueService = venueService;
    }

    // CREATE VENUE
    @PostMapping
    public ResponseEntity<Venue> createVenue(
            @Valid @RequestBody VenueRequest request) {

        Venue venue = mapToEntity(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(venueService.createVenue(venue));
    }

    // GET ALL VENUES
    @GetMapping
    public ResponseEntity<List<Venue>> getAllVenues() {

        return ResponseEntity.ok(
                venueService.getAllVenues());
    }

    // GET VENUE BY ID
    @GetMapping("/{id}")
    public ResponseEntity<Venue> getVenueById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                venueService.getVenueById(id));
    }

    // UPDATE VENUE
    @PutMapping("/{id}")
    public ResponseEntity<Venue> updateVenue(
            @PathVariable Long id,
            @Valid @RequestBody VenueRequest request) {

        return ResponseEntity.ok(
                venueService.updateVenue(
                    id, mapToEntity(request)));
    }

    // DELETE VENUE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVenue(
            @PathVariable Long id) {

        venueService.deleteVenue(id);

        return ResponseEntity.noContent().build();
    }

    // SEARCH BY CITY
    @GetMapping("/search/city")
    public ResponseEntity<List<Venue>> searchByCity(
            @RequestParam String city) {

        return ResponseEntity.ok(
                venueService.searchByCity(city));
    }

    // SEARCH BY NAME
    @GetMapping("/search/name")
    public ResponseEntity<List<Venue>> searchByName(
            @RequestParam String name) {

        return ResponseEntity.ok(
                venueService.searchByName(name));
    }

    // GET VENUES BY OWNER
    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<Venue>> getVenuesByOwner(
            @PathVariable Long ownerId) {

        return ResponseEntity.ok(
                venueService.getVenuesByOwner(ownerId));
    }

    // GET VENUES BY STATUS
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Venue>> getVenuesByStatus(
            @PathVariable VenueStatus status) {

        return ResponseEntity.ok(
                venueService.getVenuesByStatus(status));
    }

    // CONVERT DTO INTO ENTITY
    private Venue mapToEntity(VenueRequest request) {

        Venue venue = new Venue();

        venue.setOwnerId(request.ownerId());
        venue.setName(request.name());
        venue.setDescription(request.description());
        venue.setCity(request.city());
        venue.setAddress(request.address());
        venue.setEstablishedDate(
                request.establishedDate());
        venue.setStyle(request.style());

        return venue;
    }

}
