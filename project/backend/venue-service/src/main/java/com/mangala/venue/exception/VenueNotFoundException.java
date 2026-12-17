package com.mangala.venue.exception;

public class VenueNotFoundException extends RuntimeException {

    public VenueNotFoundException(Long id) {
        super("Venue not found with ID: " + id);
    }

}
