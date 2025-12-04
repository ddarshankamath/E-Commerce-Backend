package com.darshan.ecom.kafka;


import com.darshan.ecom.email.EmailService;
import com.darshan.ecom.kafka.payment.PaymentConfirmation;

import com.darshan.ecom.kafka.order.OrderConfirmation;
import com.darshan.ecom.notification.Notification;
import com.darshan.ecom.notification.NotificationRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

import static com.darshan.ecom.notification.NotificationType.ORDER_CONFIRMATION;
import static com.darshan.ecom.notification.NotificationType.PAYMENT_CONFIRMATION;
import static java.lang.String.format;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationConsumer {
    private  final NotificationRepository repository;
    private final EmailService emailService;

    @KafkaListener(topics = "payment-topic")
    public void consumePaymentSuccessNotifications(@Payload String payload) throws MessagingException, JsonProcessingException {
        System.out.println("%%%%%%%%%%%"+payload);
        log.info(format("Consuming the message from payment-topic Topic:: %s", payload));
        PaymentConfirmation paymentConfirmation = new ObjectMapper().readValue(payload, PaymentConfirmation.class);
        System.out.println("+++++++++++++"+paymentConfirmation);
        repository.save(
                Notification.builder()
                        .type(PAYMENT_CONFIRMATION)
                        .notificationDate(LocalDateTime.now())
                        .paymentConfirmation(paymentConfirmation)
                        .build()
        );
        System.out.println("savedddddd");
        var customerName=paymentConfirmation.customerFirstname()+" "+paymentConfirmation.customerLastname();
        emailService.sendPaymentSucessEmail(
                paymentConfirmation.customerEmail(),
                customerName,
                paymentConfirmation.amount(),
                paymentConfirmation.orderReference()
        );
    }

        @KafkaListener(topics = "order-topic")
        public void consumeOrderConfirmationNotifications(@Payload String  payload) throws MessagingException, JsonProcessingException {
            log.info(format("Consuming the message from order-topic Topic:: %s", payload));
            System.out.println("%%%%%%%%%%%"+payload);
            OrderConfirmation orderConfirmation = new ObjectMapper().readValue(payload, OrderConfirmation.class);
            repository.save(
                    Notification.builder()
                            .type(ORDER_CONFIRMATION)
                            .notificationDate(LocalDateTime.now())
                            .orderConfirmation(orderConfirmation)
                            .build()
            );
            var customerName=orderConfirmation.customer().firstname()+" "+orderConfirmation.customer().lastname();
            emailService.sendOrderConfirmationEmail(
                    orderConfirmation.
                            customer().email(),
                    customerName,
                    orderConfirmation.totalAmount(),
                    orderConfirmation.orderReference(),
                    orderConfirmation.products()
            );


    }



    }

