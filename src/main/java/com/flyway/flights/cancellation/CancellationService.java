package com.flyway.flights.cancellation;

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
public class CancellationService {

    private final WebClient duffelWebClient;
    private final CancellationMapper cancellationMapper;

    public ApiResponse<OrderCancellationResponse> cancelOrder(String orderId) {
        Map<String, Object> body = Map.of("data", Map.of("order_id", orderId));

        SupplierOrderCancellationResponse quoteResponse = duffelWebClient.post()
                .uri("/air/order_cancellations")
                .bodyValue(body)
                .retrieve()
                .onStatus(HttpStatusCode::isError, clientResponse ->
                        clientResponse.bodyToMono(String.class)
                                .map(errorBody -> new ApiException(
                                        ErrorCode.BAD_REQUEST,
                                        "Duffel API error: " + errorBody)))
                .bodyToMono(SupplierOrderCancellationResponse.class)
                .block();

        if (quoteResponse == null || quoteResponse.getData() == null
                || quoteResponse.getData().getId() == null) {
            throw new ApiException(ErrorCode.BAD_REQUEST, "Failed to initiate order cancellation");
        }

        String cancellationId = quoteResponse.getData().getId();

        SupplierOrderCancellationResponse confirmedResponse = duffelWebClient.post()
                .uri("/air/order_cancellations/{id}/actions/confirm", cancellationId)
                .retrieve()
                .onStatus(HttpStatusCode::isError, clientResponse ->
                        clientResponse.bodyToMono(String.class)
                                .map(errorBody -> new ApiException(
                                        ErrorCode.BAD_REQUEST,
                                        "Duffel API error: " + errorBody)))
                .bodyToMono(SupplierOrderCancellationResponse.class)
                .block();

        OrderCancellationResponse cancellation = cancellationMapper.toCancellationResponse(confirmedResponse);
        return ApiResponse.success("Order cancelled successfully",
                cancellation != null ? List.of(cancellation) : List.of());
    }
}
