package com.mangala.venue.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "venue_images")
public class VenueImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "image_id")
    private Long imageId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "venue_id", nullable = false)
    private Venue venue;

    @Column(name = "image_url", nullable = false, length = 1000)
    private String imageUrl;

    @Column(name = "image_category", nullable = false, length = 50)
    private String imageCategory;

    public VenueImage() {}

    public Long getImageId() {
        return imageId;
    }

    public Venue getVenue() {
        return venue;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public String getImageCategory() {
        return imageCategory;
    }
}
