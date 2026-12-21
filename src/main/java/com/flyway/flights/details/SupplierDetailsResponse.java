package com.flyway.flights.details;

import java.util.List;

import lombok.Data;

@Data
public class SupplierDetailsResponse {

    private OfferData data;

    @Data
    public static class OfferData {
        private String id;
        private String createdAt;
        private String updatedAt;
        private String expiresAt;
        private Boolean liveMode;
        private String baseAmount;
        private String baseCurrency;
        private String taxAmount;
        private String taxCurrency;
        private String totalAmount;
        private String totalCurrency;
        private String totalEmissionsKg;
        private Boolean partial;
        private Boolean passengerIdentityDocumentsRequired;
        private Airline owner;
        private Conditions conditions;
        private PaymentRequirements paymentRequirements;
        private List<Passenger> passengers;
        private List<AvailableService> availableServices;
        private List<Slice> slices;
    }

    @Data
    public static class Airline {
        private String id;
        private String iataCode;
        private String name;
        private String logoSymbolUrl;
        private String logoLockupUrl;
    }

    @Data
    public static class Conditions {
        private ConditionDetail changeBeforeDeparture;
        private ConditionDetail refundBeforeDeparture;
    }

    @Data
    public static class ConditionDetail {
        private Boolean allowed;
        private String penaltyAmount;
        private String penaltyCurrency;
    }

    @Data
    public static class PaymentRequirements {
        private Boolean requiresInstantPayment;
        private String paymentRequiredBy;
        private String priceGuaranteeExpiresAt;
    }

    @Data
    public static class Passenger {
        private String id;
        private String type;
        private Integer age;
        private String givenName;
        private String familyName;
    }

    @Data
    public static class AvailableService {
        private String id;
        private String type;
        private String totalAmount;
        private String totalCurrency;
        private Integer maximumQuantity;
        private List<String> passengerIds;
        private List<String> segmentIds;
    }

    @Data
    public static class Slice {
        private String id;
        private String duration;
        private String fareBrandName;
        private Place origin;
        private Place destination;
        private List<Segment> segments;
    }

    @Data
    public static class Place {
        private String id;
        private String iataCode;
        private String name;
        private String cityName;
        private String timeZone;
    }

    @Data
    public static class Segment {
        private String id;
        private String departingAt;
        private String arrivingAt;
        private String originTerminal;
        private String destinationTerminal;
        private String duration;
        private String marketingCarrierFlightNumber;
        private Airline marketingCarrier;
        private Place origin;
        private Place destination;
    }
}
