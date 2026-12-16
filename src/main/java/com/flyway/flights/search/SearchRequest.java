package com.flyway.flights.search;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class SearchRequest {

    @NotEmpty(message = "At least one slice is required")
    @Valid
    private List<Slice> slices;

    @NotEmpty(message = "At least one passenger is required")
    @Valid
    private List<Passenger> passengers;

    @Data
    public static class Slice {

        @NotBlank(message = "Origin is required")
        private String origin;

        @NotBlank(message = "Destination is required")
        private String destination;

        @NotBlank(message = "Departure date is required")
        private String departureDate;
    }

    @Data
    public static class Passenger {

        @NotBlank(message = "Passenger name is required")
        private String name;

        @NotNull(message = "Passenger age is required")
        @Min(value = 0, message = "Passenger age must be non-negative")
        private Integer age;
    }
}
