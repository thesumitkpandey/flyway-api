package com.flyway.flights.cancellation;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OrderCancellationResponse {

    private String cancellationId;
    private String orderId;
    private String refundAmount;
    private String refundCurrency;
    private String refundTo;
    private String expiresAt;
    private String confirmedAt;
}
