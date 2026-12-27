package com.scooter.telemetry_service;

import java.util.Random;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ScooterSeeder implements CommandLineRunner {
    private record Area(City city, String prefix, double lat, double lng) {}

    private final ScooterRepository scooters;

    public ScooterSeeder(ScooterRepository scooters) {
        this.scooters = scooters;
    }

    @Override
    public void run(String... args) {
        if (scooters.count() > 0) return;
        var areas = new Area[] {
            new Area(City.SKOPJE, "CEN", 41.9961, 21.4316), new Area(City.SKOPJE, "KAR", 42.0040, 21.4000),
            new Area(City.SKOPJE, "AER", 41.9850, 21.4650), new Area(City.OHRID, "OHR", 41.1125, 20.8016),
            new Area(City.BITOLA, "BIT", 41.0310, 21.3345)
        };
        var random = new Random(1);
        for (var a : areas) {
            for (int i = 1; i <= 8; i++) {
                scooters.save(new Scooter(a.city(), a.prefix() + "-" + i,
                        a.lat() + random.nextGaussian() * 0.002,
                        a.lng() + random.nextGaussian() * 0.002,
                        20 + random.nextInt(81)));
            }
        }
    }
}
