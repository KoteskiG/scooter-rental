package com.scooter.main_app;

import java.time.Duration;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class TelemetryClient {
    private final RestClient client;

    public TelemetryClient(@Value("${telemetry.url}") String url,
                           @Value("${telemetry.key}") String key) {
        var factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(Duration.ofSeconds(2));
        factory.setReadTimeout(Duration.ofSeconds(2));
        client = RestClient.builder().baseUrl(url).requestFactory(factory)
                .defaultHeader("X-API-Key", key).build();
    }

    public List<ScooterDto> scooters(City city) {
        return client.get().uri("/api/scooters?city={city}", city).retrieve()
                .body(new ParameterizedTypeReference<>() {});
    }
}
