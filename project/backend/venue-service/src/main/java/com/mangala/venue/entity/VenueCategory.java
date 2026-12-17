package com.mangala.venue.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "venue_categories")
public class VenueCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id")
    private Long categoryId;

    @Column(name = "category_name", nullable = false,
            unique = true, length = 100)
    private String categoryName;

    @Column(length = 500)
    private String description;

    public VenueCategory() {}

    public Long getCategoryId() {
        return categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public String getDescription() {
        return description;
    }
}
