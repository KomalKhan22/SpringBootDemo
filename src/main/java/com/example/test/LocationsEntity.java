package com.example.test;

import jakarta.persistence.*;

@Entity
@Table(name = "locations")
public class LocationsEntity {

    public Integer getLocationId() {
        return locationId;
    }

    public void setLocationId(Integer locationId) {
        this.locationId = locationId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "loc_id")
    private Integer locationId;

    @Column(name = "name")
    private String name;

}
