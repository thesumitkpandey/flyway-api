package com.flyway.flights.search;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class SearchMapper {

    public SupplierSearchRequest toSupplierRequest(SearchRequest request) {
        LocalDate today = LocalDate.now();

        List<SupplierSearchRequest.Slice> slices = request.getSlices().stream()
                .map(slice -> SupplierSearchRequest.Slice.builder()
                        .origin(slice.getOrigin())
                        .destination(slice.getDestination())
                        .departureDate(slice.getDepartureDate())
                        .build())
                .toList();

        List<SupplierSearchRequest.Passenger> passengers = request.getPassengers().stream()
                .map(passenger -> SupplierSearchRequest.Passenger.builder()
                        .name(passenger.getName())
                        .age(Math.max(0, Period.between(passenger.getDob(), today).getYears()))
                        .build())
                .toList();

        return SupplierSearchRequest.builder()
                .slices(slices)
                .passengers(passengers)
                .build();
    }

    public List<SearchResponse> toSearchResponses(SupplierSearchResponse supplierResponse) {
        if (supplierResponse == null || supplierResponse.getData() == null
                || supplierResponse.getData().getOffers() == null) {
            return List.of();
        }

        return supplierResponse.getData().getOffers().stream()
                .map(offer -> SearchResponse.builder()
                        .offerId(offer.getId())
                        .airlineName(offer.getOwner() != null ? offer.getOwner().getName() : null)
                        .airlineLogo(offer.getOwner() != null ? offer.getOwner().getLogoSymbolUrl() : null)
                        .totalAmount(offer.getTotalAmount())
                        .totalCurrency(offer.getTotalCurrency())
                        .expiresAt(offer.getExpiresAt())
                        .slices(mapSlices(offer.getSlices()))
                        .build())
                .toList();
    }

    private List<SearchResponse.SliceSummary> mapSlices(List<SupplierSearchResponse.Slice> slices) {
        if (slices == null) {
            return List.of();
        }

        return slices.stream()
                .map(slice -> {
                    List<SupplierSearchResponse.Segment> segments = slice.getSegments();
                    SupplierSearchResponse.Segment first = (segments != null && !segments.isEmpty())
                            ? segments.get(0) : null;
                    SupplierSearchResponse.Segment last = (segments != null && !segments.isEmpty())
                            ? segments.get(segments.size() - 1) : null;

                    String flightNumber = null;
                    if (first != null && first.getMarketingCarrier() != null
                            && first.getMarketingCarrierFlightNumber() != null) {
                        flightNumber = first.getMarketingCarrier().getIataCode()
                                + first.getMarketingCarrierFlightNumber();
                    }

                    return SearchResponse.SliceSummary.builder()
                            .origin(slice.getOrigin() != null ? slice.getOrigin().getIataCode() : null)
                            .destination(slice.getDestination() != null ? slice.getDestination().getIataCode() : null)
                            .departureTime(first != null ? first.getDepartingAt() : null)
                            .arrivalTime(last != null ? last.getArrivingAt() : null)
                            .duration(slice.getDuration())
                            .stops(segments != null ? Math.max(0, segments.size() - 1) : 0)
                            .flightNumber(flightNumber)
                            .layovers(mapLayovers(segments))
                            .build();
                })
                .toList();
    }

    private List<SearchResponse.Layover> mapLayovers(List<SupplierSearchResponse.Segment> segments) {
        if (segments == null || segments.size() <= 1) {
            return List.of();
        }

        List<SearchResponse.Layover> layovers = new ArrayList<>();
        for (int i = 0; i < segments.size() - 1; i++) {
            SupplierSearchResponse.Segment current = segments.get(i);
            SupplierSearchResponse.Segment next = segments.get(i + 1);
            SupplierSearchResponse.Place stop = current.getDestination();

            layovers.add(SearchResponse.Layover.builder()
                    .airportCode(stop != null ? stop.getIataCode() : null)
                    .airportName(stop != null ? stop.getName() : null)
                    .cityName(stop != null ? stop.getCityName() : null)
                    .arrivalTime(current.getArrivingAt())
                    .departureTime(next.getDepartingAt())
                    .build());
        }
        return layovers;
    }
}
