package com.flyway.flights.cancellation;

import org.springframework.stereotype.Component;

@Component
public class CancellationMapper {

    public OrderCancellationResponse toCancellationResponse(
            SupplierCancellationResponse supplierResponse) {
        if (supplierResponse == null || supplierResponse.getData() == null) {
            return null;
        }
        SupplierCancellationResponse.CancellationData data = supplierResponse.getData();
        return OrderCancellationResponse.builder()
                .cancellationId(data.getId())
                .orderId(data.getOrderId())
                .refundAmount(data.getRefundAmount())
                .refundCurrency(data.getRefundCurrency())
                .refundTo(data.getRefundTo())
                .expiresAt(data.getExpiresAt())
                .confirmedAt(data.getConfirmedAt())
                .build();
    }
}
