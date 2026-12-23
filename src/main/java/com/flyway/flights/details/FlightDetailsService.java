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
    private final FlightDetailsMapper flightDetailsMapper;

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

        FlightDetailsResponse details = flightDetailsMapper.toFlightDetailsResponse(supplierResponse);
        return ApiResponse.success("Flight details fetched successfully",
                details != null ? List.of(details) : List.of());
    }
}
