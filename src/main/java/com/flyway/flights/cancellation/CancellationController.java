package com.flyway.flights.cancellation;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flyway.common.ApiResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/flights/orders/cancellations")
@RequiredArgsConstructor
public class CancellationController {

    private final CancellationService cancellationService;

    @PostMapping
    public ResponseEntity<ApiResponse<OrderCancellationResponse>> cancelOrder(
            @Valid @RequestBody CancelOrderRequest request) {
        return ResponseEntity.ok(cancellationService.cancelOrder(request));
    }
}
