package com.mangala.venue.service;

import com.mangala.venue.dto.*;
import com.mangala.venue.entity.*;
import com.mangala.venue.enums.VenueStatus;
import com.mangala.venue.repository.*;
import com.mangala.venue.exception.*;
import com.mangala.venue.mapper.VenueMapper;

import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class VenueService {

    private final VenueRepository venueRepository;
    private final VenueCategoryRepository categoryRepository;
    private final VenueSpaceRepository spaceRepository;
    private final VenueImageRepository imageRepository;
    private final VenueMapper mapper;

    public VenueService(
            VenueRepository venueRepository,
            VenueCategoryRepository categoryRepository,
            VenueSpaceRepository spaceRepository,
            VenueImageRepository imageRepository,
            VenueMapper mapper) {

        this.venueRepository = venueRepository;
        this.categoryRepository = categoryRepository;
        this.spaceRepository = spaceRepository;
        this.imageRepository = imageRepository;
        this.mapper = mapper;
    }

    public VenueResponse createVenue(VenueRequest request) {

        VenueCategory category =
            findCategory(request.categoryId());

        Venue venue = mapper.toEntity(request, category);

        venue.setStatus(VenueStatus.PENDING_APPROVAL);

        return mapper.toResponse(
            venueRepository.saveAndFlush(venue));
    }

    @Transactional(readOnly = true)
    public PageResponse<VenueResponse> getAllVenues(
            Pageable pageable) {

        return PageResponse.from(
            venueRepository.findAll(pageable)
                .map(mapper::toResponse));
    }

    @Transactional(readOnly = true)
    public VenueResponse getVenueById(Long id) {
        return mapper.toResponse(findVenue(id));
    }

    public VenueResponse updateVenue(
            Long id, VenueRequest request) {

        Venue venue = findVenue(id);

        if (!venue.getOwnerId().equals(request.ownerId())) {
            throw new ResourceConflictException(
                "Venue ownership cannot be changed");
        }

        VenueCategory category =
            findCategory(request.categoryId());

        mapper.updateEntity(venue, request, category);

        return mapper.toResponse(
            venueRepository.saveAndFlush(venue));
    }

    public void deleteVenue(Long id) {

        Venue venue = findVenue(id);

        if (spaceRepository.existsByVenue_VenueId(id)
                || imageRepository.existsByVenue_VenueId(id)) {

            throw new ResourceConflictException(
                "Venue contains associated spaces or images");
        }

        venueRepository.delete(venue);
        venueRepository.flush();
    }

    @Transactional(readOnly = true)
    public PageResponse<VenueResponse> searchByCity(
            String city, Pageable pageable) {

        return PageResponse.from(
            venueRepository.findByCity(city, pageable)
                .map(mapper::toResponse));
    }

    @Transactional(readOnly = true)
    public PageResponse<VenueResponse> searchByName(
            String name, Pageable pageable) {

        return PageResponse.from(
            venueRepository
                .findByNameContainingIgnoreCase(name, pageable)
                .map(mapper::toResponse));
    }

    @Transactional(readOnly = true)
    public PageResponse<VenueResponse> getVenuesByOwner(
            Long ownerId, Pageable pageable) {

        return PageResponse.from(
            venueRepository.findByOwnerId(ownerId, pageable)
                .map(mapper::toResponse));
    }

    @Transactional(readOnly = true)
    public PageResponse<VenueResponse> getVenuesByStatus(
            VenueStatus status, Pageable pageable) {

        return PageResponse.from(
            venueRepository.findByStatus(status, pageable)
                .map(mapper::toResponse));
    }

    @Transactional(readOnly = true)
    public List<VenueSpaceResponse> getVenueSpaces(Long id) {

        return findVenue(id).getSpaces()
            .stream()
            .map(mapper::toSpaceResponse)
            .toList();
    }

    private Venue findVenue(Long id) {

        return venueRepository.findById(id)
            .orElseThrow(() -> new VenueNotFoundException(id));
    }

    private VenueCategory findCategory(Long id) {

        return categoryRepository.findById(id)
            .orElseThrow(() -> new CategoryNotFoundException(id));
    }
}
