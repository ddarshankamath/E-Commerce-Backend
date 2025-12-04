package com.darshan.ecom.email;

import lombok.*;

public enum EmailTemplate {
    PAYMENT_CONFIRMATION("payment-confirmation.html", "Payment Sucesfully Processed"),
    ORDER_CONFIRMATION("order-confirmation.html", "Order Sucesfully Processed");

    @Getter
    private final String template;
    @Getter
    private final String subject;
    EmailTemplate(String template,String subject){
        this.subject=subject;
        this.template=template;
    }


}
