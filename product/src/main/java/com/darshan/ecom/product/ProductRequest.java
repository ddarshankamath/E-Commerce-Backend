package com.darshan.ecom.product;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProductRequest(
        Integer id,
        @NotNull(message = "Product name Required")
        String name,
        @NotNull(message = "description is required")
        String description,
        @Positive(message = "quantity should be possitive")
        double availableQuantity,
        @Positive(message = "price should be possitive")
        BigDecimal price,
        @NotNull(message = "category should be required")
        Integer categoryId) {

}
