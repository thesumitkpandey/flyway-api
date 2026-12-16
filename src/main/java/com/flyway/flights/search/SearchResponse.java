package com.flyway.flights.search;

import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SearchResponse {

    private String offerId;
    private String airlineName;
    private String airlineLogo;
    private String totalAmount;
    private String totalCurrency;
    private String expiresAt;
    private List<SliceSummary> slices;

    @Data
    @Builder
    public static class SliceSummary {
        private String origin;
        private String destination;
        private String departureTime;
        private String arrivalTime;
        private String duration;
        private int stops;
        private String flightNumber;
        private List<Layover> layovers;
    }

    @Data
    @Builder
    public static class Layover {
        private String airportCode;
        private String airportName;
        private String cityName;
        private String arrivalTime;
        private String departureTime;
    }
}
