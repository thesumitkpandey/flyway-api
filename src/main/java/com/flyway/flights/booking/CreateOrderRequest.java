package com.flyway.flights.booking;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateOrderRequest {

    @NotEmpty(message = "At least one selected offer is required")
    private List<String> selectedOffers;

    @NotEmpty(message = "At least one passenger is required")
    @Valid
    private List<Passenger> passengers;

    @NotEmpty(message = "At least one payment is required")
    @Valid
    private List<Payment> payments;

    private String type;

    @Valid
    private List<ServiceItem> services;

    @Data
    public static class Passenger {

        @NotBlank(message = "Passenger ID is required")
        private String id;

        @NotBlank(message = "Passenger title is required")
        private String title;

        @NotBlank(message = "Gender is required")
        private String gender;

        @NotBlank(message = "Given name is required")
        private String givenName;

        @NotBlank(message = "Family name is required")
        private String familyName;

        @NotBlank(message = "Date of birth is required")
        private String bornOn;

        @NotBlank(message = "Email is required")
        @Email(message = "Email must be valid")
        private String email;

        @NotBlank(message = "Phone number is required")
        private String phoneNumber;
    }

    @Data
    public static class Payment {

        @NotBlank(message = "Payment type is required")
        private String type;

        @NotBlank(message = "Payment amount is required")
        private String amount;

        @NotBlank(message = "Payment currency is required")
        private String currency;
    }

    @Data
    public static class ServiceItem {

        @NotBlank(message = "Service ID is required")
        private String id;

        @NotNull(message = "Service quantity is required")
        private Integer quantity;
    }
}
