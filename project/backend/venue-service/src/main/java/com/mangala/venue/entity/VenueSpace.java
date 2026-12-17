package com.mangala.venue.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "venue_spaces",
       uniqueConstraints = @UniqueConstraint(
           name = "uk_venue_space",
           columnNames = {"venue_id", "space_name"}
       ))
public class VenueSpace {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "space_id")
    private Long spaceId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "venue_id", nullable = false)
    private Venue venue;

    @Column(name = "space_name", nullable = false, length = 150)
    private String spaceName;

    @Column(name = "seating_capacity", nullable = false)
    private Integer seatingCapacity;

    @Column(name = "floating_capacity", nullable = false)
    private Integer floatingCapacity;

    @Column(name = "base_price", nullable = false,
            precision = 12, scale = 2)
    private BigDecimal basePrice;

    public VenueSpace() {}

    public Long getSpaceId() {
        return spaceId;
    }

    public Venue getVenue() {
        return venue;
    }

    public String getSpaceName() {
        return spaceName;
    }

    public Integer getSeatingCapacity() {
        return seatingCapacity;
    }

    public Integer getFloatingCapacity() {
        return floatingCapacity;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }
}
