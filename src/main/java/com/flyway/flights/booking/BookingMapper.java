package com.flyway.flights.booking;

import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class BookingMapper {

    public BookingResponse toBookingResponse(SupplierBookingResponse supplierResponse) {
        if (supplierResponse == null || supplierResponse.getData() == null) {
            return null;
        }

        SupplierBookingResponse.OrderData data = supplierResponse.getData();

        return BookingResponse.builder()
                .orderId(data.getId())
                .bookingReference(data.getBookingReference())
                .airlineName(data.getOwner() != null ? data.getOwner().getName() : null)
                .airlineLogo(data.getOwner() != null ? data.getOwner().getLogoSymbolUrl() : null)
                .totalAmount(data.getTotalAmount())
                .totalCurrency(data.getTotalCurrency())
                .createdAt(data.getCreatedAt())
                .passengers(mapPassengers(data.getPassengers()))
                .slices(mapSlices(data.getSlices()))
                .build();
    }

    private List<BookingResponse.PassengerSummary> mapPassengers(
            List<SupplierBookingResponse.Passenger> passengers) {
        if (passengers == null) {
            return List.of();
        }
        return passengers.stream()
                .map(p -> BookingResponse.PassengerSummary.builder()
                        .id(p.getId())
                        .givenName(p.getGivenName())
                        .familyName(p.getFamilyName())
                        .email(p.getEmail())
                        .build())
                .toList();
    }

    private List<BookingResponse.SliceSummary> mapSlices(
            List<SupplierBookingResponse.Slice> slices) {
        if (slices == null) {
            return List.of();
        }
        return slices.stream()
                .map(slice -> {
                    List<SupplierBookingResponse.Segment> segments = slice.getSegments();
                    SupplierBookingResponse.Segment first = (segments != null && !segments.isEmpty())
                            ? segments.get(0) : null;
                    SupplierBookingResponse.Segment last = (segments != null && !segments.isEmpty())
                            ? segments.get(segments.size() - 1) : null;

                    return BookingResponse.SliceSummary.builder()
                            .origin(slice.getOrigin() != null ? slice.getOrigin().getIataCode() : null)
                            .destination(slice.getDestination() != null ? slice.getDestination().getIataCode() : null)
                            .departureTime(first != null ? first.getDepartingAt() : null)
                            .arrivalTime(last != null ? last.getArrivingAt() : null)
                            .duration(slice.getDuration())
                            .build();
                })
                .toList();
    }
}
