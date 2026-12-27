package com.scooter.main_app;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClientException;

@RestController
public class ScooterApiController {
    private final TelemetryClient telemetry;

    public ScooterApiController(TelemetryClient telemetry) {
        this.telemetry = telemetry;
    }

    @GetMapping("/api/scooters")
    List<ScooterDto> scooters(@RequestParam City city) {
        return telemetry.scooters(city);
    }

    @ExceptionHandler(RestClientException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    void unavailable() {}
}
