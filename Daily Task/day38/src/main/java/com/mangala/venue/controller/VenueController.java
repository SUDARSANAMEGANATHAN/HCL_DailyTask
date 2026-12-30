package com.mangala.venue.controller;

import com.mangala.venue.dto.*;
import com.mangala.venue.enums.VenueStatus;
import com.mangala.venue.service.VenueService;

import jakarta.validation.Valid;

import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/venues")
public class VenueController {

    private final VenueService venueService;

    private static final Set<String> ALLOWED_SORT_FIELDS =
        Set.of("venueId", "name", "city", "createdAt", "style");

    public VenueController(VenueService venueService) {
        this.venueService = venueService;
    }

    @PostMapping
    public ResponseEntity<VenueResponse> createVenue(
            @Valid @RequestBody VenueRequest request) {

        VenueResponse response =
            venueService.createVenue(request);

        return ResponseEntity.created(
            URI.create("/api/venues/" + response.venueId()))
            .body(response);
    }

    @GetMapping
    public ResponseEntity<PageResponse<VenueResponse>>
            getAllVenues(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "venueId,asc") String sort) {

        return ResponseEntity.ok(
            venueService.getAllVenues(
                createPageable(page, size, sort)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<VenueResponse> getVenueById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
            venueService.getVenueById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<VenueResponse> updateVenue(
            @PathVariable Long id,
            @Valid @RequestBody VenueRequest request) {

        return ResponseEntity.ok(
            venueService.updateVenue(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVenue(
            @PathVariable Long id) {

        venueService.deleteVenue(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/city")
    public ResponseEntity<PageResponse<VenueResponse>>
            searchByCity(
            @RequestParam String city,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "venueId,asc") String sort) {

        return ResponseEntity.ok(
            venueService.searchByCity(
                city, createPageable(page, size, sort)));
    }

    @GetMapping("/search/name")
    public ResponseEntity<PageResponse<VenueResponse>>
            searchByName(
            @RequestParam String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "venueId,asc") String sort) {

        return ResponseEntity.ok(
            venueService.searchByName(
                name, createPageable(page, size, sort)));
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<PageResponse<VenueResponse>>
            getVenuesByOwner(
            @PathVariable Long ownerId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "venueId,asc") String sort) {

        return ResponseEntity.ok(
            venueService.getVenuesByOwner(
                ownerId, createPageable(page, size, sort)));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<PageResponse<VenueResponse>>
            getVenuesByStatus(
            @PathVariable VenueStatus status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "venueId,asc") String sort) {

        return ResponseEntity.ok(
            venueService.getVenuesByStatus(
                status, createPageable(page, size, sort)));
    }

    @GetMapping("/{id}/spaces")
    public ResponseEntity<List<VenueSpaceResponse>>
            getVenueSpaces(@PathVariable Long id) {

        return ResponseEntity.ok(
            venueService.getVenueSpaces(id));
    }

    private Pageable createPageable(
            int page, int size, String sort) {

        if (page < 0 || size < 1 || size > 100) {
            throw new IllegalArgumentException(
                "Page must be non-negative and size must be 1 to 100");
        }

        String[] parts = sort.split(",", -1);

        if (parts.length != 2
                || !ALLOWED_SORT_FIELDS.contains(parts[0])) {

            throw new IllegalArgumentException(
                "Invalid sort field or format");
        }

        Sort.Direction direction =
            Sort.Direction.fromString(parts[1]);

        Sort ordering = Sort.by(direction, parts[0]);

        if (!parts[0].equals("venueId")) {
            ordering = ordering.and(Sort.by("venueId"));
        }

        return PageRequest.of(page, size, ordering);
    }
}
