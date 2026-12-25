package com.flyway.flights.booking;

import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class BookingResponse {

    private String orderId;
    private String bookingReference;
    private String airlineName;
    private String airlineLogo;
    private String totalAmount;
    private String totalCurrency;
    private String createdAt;
    private List<PassengerSummary> passengers;
    private List<SliceSummary> slices;

    @Data
    @Builder
    public static class PassengerSummary {
        private String id;
        private String givenName;
        private String familyName;
        private String email;
    }

    @Data
    @Builder
    public static class SliceSummary {
        private String origin;
        private String destination;
        private String departureTime;
        private String arrivalTime;
        private String duration;
    }
}
