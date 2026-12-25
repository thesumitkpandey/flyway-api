package com.flyway.flights.search;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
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

        @NotNull(message = "Date of birth is required")
        @PastOrPresent(message = "Date of birth cannot be in the future")
        @JsonFormat(pattern = "yyyy-MM-dd")
        private LocalDate dob;
    }
}
