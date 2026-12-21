package com.flyway.flights.details;

import java.util.List;

import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.flyway.common.ApiResponse;
import com.flyway.exception.ApiException;
import com.flyway.exception.ErrorCode;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FlightDetailsService {

    private final WebClient duffelWebClient;

    public ApiResponse<FlightDetailsResponse> getOfferDetails(String offerId) {
        SupplierDetailsResponse supplierResponse = duffelWebClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/air/offers/{id}")
                        .queryParam("return_available_services", true)
                        .build(offerId))
                .retrieve()
                .onStatus(HttpStatusCode::isError, clientResponse ->
                        clientResponse.bodyToMono(String.class)
                                .map(errorBody -> new ApiException(
                                        ErrorCode.BAD_REQUEST,
                                        "Duffel API error: " + errorBody)))
                .bodyToMono(SupplierDetailsResponse.class)
                .block();

        FlightDetailsResponse details = mapToFlightDetailsResponse(supplierResponse);
        return ApiResponse.success("Flight details fetched successfully",
                details != null ? List.of(details) : List.of());
    }

    private FlightDetailsResponse mapToFlightDetailsResponse(SupplierDetailsResponse supplierResponse) {
        if (supplierResponse == null || supplierResponse.getData() == null) {
            return null;
        }

        SupplierDetailsResponse.OfferData offer = supplierResponse.getData();

        return FlightDetailsResponse.builder()
                .offerId(offer.getId())
                .airlineName(offer.getOwner() != null ? offer.getOwner().getName() : null)
                .airlineLogo(offer.getOwner() != null ? offer.getOwner().getLogoSymbolUrl() : null)
                .baseAmount(offer.getBaseAmount())
                .taxAmount(offer.getTaxAmount())
                .totalAmount(offer.getTotalAmount())
                .totalCurrency(offer.getTotalCurrency())
                .expiresAt(offer.getExpiresAt())
                .passengerIdentityDocumentsRequired(offer.getPassengerIdentityDocumentsRequired())
                .conditions(mapConditions(offer.getConditions()))
                .paymentRequirements(mapPaymentRequirements(offer.getPaymentRequirements()))
                .passengers(mapPassengers(offer.getPassengers()))
                .availableServices(mapAvailableServices(offer.getAvailableServices()))
                .slices(mapSlices(offer.getSlices()))
                .build();
    }

    private FlightDetailsResponse.Conditions mapConditions(SupplierDetailsResponse.Conditions conditions) {
        if (conditions == null) {
            return null;
        }
        return FlightDetailsResponse.Conditions.builder()
                .changeBeforeDeparture(mapConditionDetail(conditions.getChangeBeforeDeparture()))
                .refundBeforeDeparture(mapConditionDetail(conditions.getRefundBeforeDeparture()))
                .build();
    }

    private FlightDetailsResponse.ConditionDetail mapConditionDetail(
            SupplierDetailsResponse.ConditionDetail detail) {
        if (detail == null) {
            return null;
        }
        return FlightDetailsResponse.ConditionDetail.builder()
                .allowed(detail.getAllowed())
                .penaltyAmount(detail.getPenaltyAmount())
                .penaltyCurrency(detail.getPenaltyCurrency())
                .build();
    }

    private FlightDetailsResponse.PaymentRequirements mapPaymentRequirements(
            SupplierDetailsResponse.PaymentRequirements req) {
        if (req == null) {
            return null;
        }
        return FlightDetailsResponse.PaymentRequirements.builder()
                .requiresInstantPayment(req.getRequiresInstantPayment())
                .paymentRequiredBy(req.getPaymentRequiredBy())
                .priceGuaranteeExpiresAt(req.getPriceGuaranteeExpiresAt())
                .build();
    }

    private List<FlightDetailsResponse.Passenger> mapPassengers(
            List<SupplierDetailsResponse.Passenger> passengers) {
        if (passengers == null) {
            return List.of();
        }
        return passengers.stream()
                .map(p -> FlightDetailsResponse.Passenger.builder()
                        .id(p.getId())
                        .type(p.getType())
                        .age(p.getAge())
                        .build())
                .toList();
    }

    private List<FlightDetailsResponse.AvailableService> mapAvailableServices(
            List<SupplierDetailsResponse.AvailableService> services) {
        if (services == null) {
            return List.of();
        }
        return services.stream()
                .map(s -> FlightDetailsResponse.AvailableService.builder()
                        .id(s.getId())
                        .type(s.getType())
                        .totalAmount(s.getTotalAmount())
                        .totalCurrency(s.getTotalCurrency())
                        .maximumQuantity(s.getMaximumQuantity())
                        .build())
                .toList();
    }

    private List<FlightDetailsResponse.SliceDetail> mapSlices(List<SupplierDetailsResponse.Slice> slices) {
        if (slices == null) {
            return List.of();
        }
        return slices.stream()
                .map(slice -> {
                    List<SupplierDetailsResponse.Segment> segments = slice.getSegments();
                    SupplierDetailsResponse.Segment first = (segments != null && !segments.isEmpty())
                            ? segments.get(0) : null;
                    SupplierDetailsResponse.Segment last = (segments != null && !segments.isEmpty())
                            ? segments.get(segments.size() - 1) : null;

                    return FlightDetailsResponse.SliceDetail.builder()
                            .id(slice.getId())
                            .origin(slice.getOrigin() != null ? slice.getOrigin().getIataCode() : null)
                            .destination(slice.getDestination() != null ? slice.getDestination().getIataCode() : null)
                            .departureTime(first != null ? first.getDepartingAt() : null)
                            .arrivalTime(last != null ? last.getArrivingAt() : null)
                            .duration(slice.getDuration())
                            .fareBrandName(slice.getFareBrandName())
                            .segments(mapSegments(segments))
                            .build();
                })
                .toList();
    }

    private List<FlightDetailsResponse.SegmentDetail> mapSegments(
            List<SupplierDetailsResponse.Segment> segments) {
        if (segments == null) {
            return List.of();
        }
        return segments.stream()
                .map(seg -> {
                    String flightNumber = null;
                    if (seg.getMarketingCarrier() != null && seg.getMarketingCarrierFlightNumber() != null) {
                        flightNumber = seg.getMarketingCarrier().getIataCode()
                                + seg.getMarketingCarrierFlightNumber();
                    }
                    return FlightDetailsResponse.SegmentDetail.builder()
                            .id(seg.getId())
                            .origin(seg.getOrigin() != null ? seg.getOrigin().getIataCode() : null)
                            .destination(seg.getDestination() != null ? seg.getDestination().getIataCode() : null)
                            .departingAt(seg.getDepartingAt())
                            .arrivingAt(seg.getArrivingAt())
                            .originTerminal(seg.getOriginTerminal())
                            .destinationTerminal(seg.getDestinationTerminal())
                            .duration(seg.getDuration())
                            .flightNumber(flightNumber)
                            .airlineName(seg.getMarketingCarrier() != null
                                    ? seg.getMarketingCarrier().getName() : null)
                            .build();
                })
                .toList();
    }
}
