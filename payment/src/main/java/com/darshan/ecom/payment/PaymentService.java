package com.darshan.ecom.payment;

import com.darshan.ecom.notification.NotificationProducer;
import com.darshan.ecom.notification.PaymentConfirmation;
import com.darshan.ecom.notification.PaymentNotificationRequest;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class PaymentService {
    private final PaymentRepository repository;
    private final PaymentMapper mapper;
    private NotificationProducer notificationProducer;



    public Integer createPayment(PaymentRequest request) {
        System.out.println("creating payment with name "+request.customer().firstName());
        var payment=repository.save(mapper.toPayment(request));
        notificationProducer.sendNotifiaction(
                new PaymentConfirmation(
                        request.orderReference(),
                        request.amount(),
                        request.paymentMethod(),
                        request.customer().firstName(),
                        request.customer().lastName(),
                        request.customer().email()
                )
        );
        return payment.getId();

    }
}
