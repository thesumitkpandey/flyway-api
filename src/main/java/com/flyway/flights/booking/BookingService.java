package com.flyway.flights.booking;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.flyway.common.ApiResponse;
import com.flyway.exception.ApiException;
import com.flyway.exception.ErrorCode;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final WebClient duffelWebClient;
    private final BookingMapper bookingMapper;

    public ApiResponse<BookingResponse> createOrder(BookingRequest request) {
        Map<String, Object> body = Map.of("data", request);

        SupplierBookingResponse supplierResponse = duffelWebClient.post()
                .uri("/air/orders")
                .bodyValue(body)
                .retrieve()
                .onStatus(HttpStatusCode::isError, clientResponse ->
                        clientResponse.bodyToMono(String.class)
                                .map(errorBody -> new ApiException(
                                        ErrorCode.BAD_REQUEST,
                                        "Duffel API error: " + errorBody)))
                .bodyToMono(SupplierBookingResponse.class)
                .block();

        BookingResponse order = bookingMapper.toBookingResponse(supplierResponse);
        return ApiResponse.success("Order created successfully",
                order != null ? List.of(order) : List.of());
    }
}
