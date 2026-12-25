package com.flyway.flights.booking;

import java.util.List;

import lombok.Data;

@Data
public class SupplierBookingResponse {

    private OrderData data;

    @Data
    public static class OrderData {
        private String id;
        private String bookingReference;
        private String createdAt;
        private Boolean liveMode;
        private String baseAmount;
        private String baseCurrency;
        private String taxAmount;
        private String taxCurrency;
        private String totalAmount;
        private String totalCurrency;
        private Airline owner;
        private List<Passenger> passengers;
        private List<Slice> slices;
    }

    @Data
    public static class Airline {
        private String id;
        private String iataCode;
        private String name;
        private String logoSymbolUrl;
    }

    @Data
    public static class Passenger {
        private String id;
        private String type;
        private String title;
        private String givenName;
        private String familyName;
        private String bornOn;
        private String email;
        private String phoneNumber;
    }

    @Data
    public static class Slice {
        private String id;
        private String duration;
        private Place origin;
        private Place destination;
        private List<Segment> segments;
    }

    @Data
    public static class Place {
        private String iataCode;
        private String name;
        private String cityName;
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
