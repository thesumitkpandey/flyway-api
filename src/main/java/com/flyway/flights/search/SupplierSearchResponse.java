package com.flyway.flights.search;

import java.util.List;

import lombok.Data;

@Data
public class SupplierSearchResponse {

    private OfferRequestData data;

    @Data
    public static class OfferRequestData {
        private String id;
        private String cabinClass;
        private String createdAt;
        private Boolean liveMode;
        private String clientKey;
        private List<Offer> offers;
    }

    @Data
    public static class Offer {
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
        private List<Slice> slices;
    }

    @Data
    public static class Airline {
        private String id;
        private String iataCode;
        private String name;
        private String logoSymbolUrl;
        private String logoLockupUrl;
        private String conditionsOfCarriageUrl;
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
    public static class Slice {
        private String id;
        private String duration;
        private String originType;
        private String destinationType;
        private String fareBrandName;
        private Place origin;
        private Place destination;
        private List<Segment> segments;
    }

    @Data
    public static class Place {
        private String id;
        private String iataCode;
        private String iataCountryCode;
        private String iataCityCode;
        private String cityName;
        private String name;
        private String timeZone;
        private String type;
    }

    @Data
    public static class Segment {
        private String id;
        private String departingAt;
        private String arrivingAt;
        private String originTerminal;
        private String destinationTerminal;
        private String distance;
        private String duration;
        private String marketingCarrierFlightNumber;
        private String operatingCarrierFlightNumber;
        private Airline marketingCarrier;
        private Airline operatingCarrier;
        private Place origin;
        private Place destination;
        private List<Object> stops;
    }
}
