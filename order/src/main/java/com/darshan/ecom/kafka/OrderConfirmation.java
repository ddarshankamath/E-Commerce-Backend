package com.darshan.ecom.kafka;

import com.darshan.ecom.customer.CustomerResponse;
import com.darshan.ecom.order.PaymentMethod;
import com.darshan.ecom.product.PurchaseResponse;

import java.math.BigDecimal;
import java.util.List;

public record OrderConfirmation(
        String orderReference,
        BigDecimal totalAmount,
        PaymentMethod paymentMethod,
        CustomerResponse customerResponse,
        List<PurchaseResponse> products
) {
}
