package com.scooter.telemetry_service;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ScooterController {
    private final ScooterRepository scooters;

    public ScooterController(ScooterRepository scooters) {
        this.scooters = scooters;
    }

    @GetMapping("/api/scooters")
    List<Scooter> byCity(@RequestParam City city) {
        return scooters.findByCity(city);
    }
}
