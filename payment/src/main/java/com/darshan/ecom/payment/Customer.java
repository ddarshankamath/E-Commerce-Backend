package com.darshan.ecom.payment;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;

@Validated
public record Customer(
        String id,
        @NotNull(message = "name is required ")
        String firstName,
        @NotNull(message = "last name required")
        String lastName,

        @NotNull(message = "email required")
        @Email(message = "not in email format")
        String email
) {
}
