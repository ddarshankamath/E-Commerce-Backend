package com.darshan.ecom.order;

import com.darshan.ecom.product.PurchaseRequest;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.List;

public record OrderRequest(
        Integer id,
        String reference,
        @Positive(message = "amount should be possitive")
        BigDecimal amount,
        @NotNull(message = "payment method should not be null")
        PaymentMethod paymentMethod,
        @NotNull(message = "customer should be present")
        @NotEmpty(message = "customer should be present")
        @NotBlank(message = "customer should be present")
        String customerId,
        @NotEmpty(message = "you should atleast purchase one product")
        List<PurchaseRequest> products
) {
}
