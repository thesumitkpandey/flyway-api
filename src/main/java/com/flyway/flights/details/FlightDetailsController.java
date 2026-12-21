package com.flyway.flights.details;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flyway.common.ApiResponse;

import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;

@Validated
@RestController
@RequestMapping("/api/v1/flights")
@RequiredArgsConstructor
public class FlightDetailsController {

    private final FlightDetailsService flightDetailsService;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<FlightDetailsResponse>> getOfferDetails(
            @PathVariable("id") @NotBlank(message = "Offer ID is required") String id) {
        return ResponseEntity.ok(flightDetailsService.getOfferDetails(id));
    }
}
