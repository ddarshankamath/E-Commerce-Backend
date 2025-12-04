package com.darshan.ecom.customer;

public record CustomerResponse(
        String id,
        String firstName,
        String lastName,
        String email
) {
}
