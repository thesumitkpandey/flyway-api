package com.flyway.flights.details;

import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class FlightDetailsResponse {

    private String offerId;
    private String airlineName;
    private String airlineLogo;
    private String baseAmount;
    private String taxAmount;
    private String totalAmount;
    private String totalCurrency;
    private String expiresAt;
    private Boolean passengerIdentityDocumentsRequired;
    private Conditions conditions;
    private PaymentRequirements paymentRequirements;
    private List<Passenger> passengers;
    private List<AvailableService> availableServices;
    private List<SliceDetail> slices;

    @Data
    @Builder
    public static class Conditions {
        private ConditionDetail changeBeforeDeparture;
        private ConditionDetail refundBeforeDeparture;
    }

    @Data
    @Builder
    public static class ConditionDetail {
        private Boolean allowed;
        private String penaltyAmount;
        private String penaltyCurrency;
    }

    @Data
    @Builder
    public static class PaymentRequirements {
        private Boolean requiresInstantPayment;
        private String paymentRequiredBy;
        private String priceGuaranteeExpiresAt;
    }

    @Data
    @Builder
    public static class Passenger {
        private String id;
        private String type;
        private Integer age;
    }

    @Data
    @Builder
    public static class AvailableService {
        private String id;
        private String type;
        private String totalAmount;
        private String totalCurrency;
        private Integer maximumQuantity;
    }

    @Data
    @Builder
    public static class SliceDetail {
        private String id;
        private String origin;
        private String destination;
        private String departureTime;
        private String arrivalTime;
        private String duration;
        private String fareBrandName;
        private List<SegmentDetail> segments;
    }

    @Data
    @Builder
    public static class SegmentDetail {
        private String id;
        private String origin;
        private String destination;
        private String departingAt;
        private String arrivingAt;
        private String originTerminal;
        private String destinationTerminal;
        private String duration;
        private String flightNumber;
        private String airlineName;
    }
}
