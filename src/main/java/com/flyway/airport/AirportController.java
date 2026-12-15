package com.flyway.airport;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.flyway.common.ApiResponse;

import jakarta.validation.constraints.NotBlank;

@Validated
@RestController
@RequestMapping("/api/v1/airports")
public class AirportController {

    private final AirportService airportService;

    public AirportController(AirportService airportService) {
        this.airportService = airportService;
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<AirportResponse>> searchAirports(
            @RequestParam("keyword") @NotBlank(message = "Keyword must not be empty") String keyword) {
        return ResponseEntity.ok(airportService.searchAirports(keyword.trim()));
    }
}
