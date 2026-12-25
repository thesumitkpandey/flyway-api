package com.flyway.flights.search;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.flyway.common.ApiResponse;
import com.flyway.exception.ApiException;
import com.flyway.exception.ErrorCode;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class SearchService {

    private final WebClient duffelWebClient;
    private final SearchMapper searchMapper;

    public ApiResponse<SearchResponse> searchFlights(SearchRequest request) {
        SupplierSearchRequest supplierRequest = searchMapper.toSupplierRequest(request);
        Map<String, Object> body = Map.of("data", supplierRequest);

        SupplierSearchResponse supplierResponse = duffelWebClient.post()
                .uri("/air/offer_requests")
                .bodyValue(body)
                .retrieve()
                .onStatus(HttpStatusCode::isError, clientResponse ->
                        clientResponse.bodyToMono(String.class)
                                .map(errorBody -> new ApiException(
                                        ErrorCode.BAD_REQUEST,
                                        "Duffel API error: " + errorBody)))
                .bodyToMono(SupplierSearchResponse.class)
                .block();

        List<SearchResponse> offers = searchMapper.toSearchResponses(supplierResponse);
        log.info("Mapped {} flight offers from Duffel", offers.size());
        return ApiResponse.success("Flights fetched successfully", offers);
    }
}
