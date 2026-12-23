package com.flyway.flights.cancellation;

import lombok.Data;

@Data
public class SupplierOrderCancellationResponse {

    private CancellationData data;

    @Data
    public static class CancellationData {
        private String id;
        private String orderId;
        private String refundAmount;
        private String refundCurrency;
        private String refundTo;
        private String expiresAt;
        private String confirmedAt;
        private String createdAt;
        private Boolean liveMode;
    }
}
