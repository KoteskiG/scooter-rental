package com.scooter.telemetry_service;

import jakarta.persistence.*;

@Entity
public class Scooter {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private City city;
    private String code;
    private double lat;
    private double lng;
    private int battery;

    protected Scooter() {}

    public Scooter(City city, String code, double lat, double lng, int battery) {
        this.city = city;
        this.code = code;
        this.lat = lat;
        this.lng = lng;
        this.battery = battery;
    }

    public Long getId() { return id; }
    public String getCode() { return code; }
    public double getLat() { return lat; }
    public double getLng() { return lng; }
    public int getBattery() { return battery; }
}
