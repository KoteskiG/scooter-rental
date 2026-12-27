package com.scooter.telemetry_service;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScooterRepository extends JpaRepository<Scooter, Long> {
    List<Scooter> findByCity(City city);
}
