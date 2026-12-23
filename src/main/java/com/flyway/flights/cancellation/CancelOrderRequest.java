package com.flyway.flights.cancellation;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CancelOrderRequest {

    @NotBlank(message = "Order ID is required")
    private String orderId;
}
