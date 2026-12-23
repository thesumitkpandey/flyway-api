package com.flyway.flights.cancellation;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flyway.common.ApiResponse;

import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;

@Validated
@RestController
@RequestMapping("/api/v1/flights")
@RequiredArgsConstructor
public class CancellationController {

    private final CancellationService cancellationService;

    @PostMapping("/cancel/{id}")
    public ResponseEntity<ApiResponse<OrderCancellationResponse>> cancelOrder(
            @PathVariable("id") @NotBlank(message = "Order ID is required") String id) {
        return ResponseEntity.ok(cancellationService.cancelOrder(id));
    }
}
