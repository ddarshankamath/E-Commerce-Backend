package com.darshan.ecom.order;


import com.darshan.ecom.customer.CustomerClient;
import com.darshan.ecom.exception.BuinessException;
import com.darshan.ecom.kafka.OrderConfirmation;
import com.darshan.ecom.kafka.OrderProducer;
import com.darshan.ecom.orderline.OrderLineRequest;
import com.darshan.ecom.orderline.OrderLineService;
import com.darshan.ecom.payment.PaymentClient;
import com.darshan.ecom.payment.PaymentRequest;
import com.darshan.ecom.product.ProductClient;
import com.darshan.ecom.product.PurchaseRequest;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final CustomerClient customerClient;
    private final ProductClient productClient;
    private final OrderRepository repository;
    private final OrderMapper mapper;
    private final OrderLineService orderLineService;
    private final OrderProducer orderProducer;
    private final PaymentClient paymentClient;
    public Integer createOrder(OrderRequest request) {
        //check customer
        System.out.println("______|||||||||check customer|||||________________");
        var customer =this.customerClient.findCustomerById(request.customerId())
                .orElseThrow(()->new BuinessException("cannot create order no customer exist with provided id"));
        System.out.println("customer is available"+customer.firstName()+customer.lastName());
        //purchase product
        System.out.println("______|||||||||purchase product|||||________________");
        var purchasedProducts =this.productClient.purchaseProducts(request.products());

        //persist the order line
        System.out.println("______|||||||||before order repository|||||________________");
        var order=this.repository.save(mapper.toOrder(request));
        System.out.println("______|||||||||before orderline|||||________________");

        for(PurchaseRequest purchaseRequest:request.products()){
            orderLineService.saveOrderLine(
                    new OrderLineRequest(
                            null,
                            order.getId(),
                            purchaseRequest.productId(),
                            purchaseRequest.quantity()
                    )
            );

        }
        //start the pa
          System.out.println("______|||||||||after order line|||||________________");
        var paymentRequest= new PaymentRequest(
                request.amount(),
                request.paymentMethod(),
                order.getId(),
                order.getReference(),
                customer

        );
        System.out.println("payyment request sent"+paymentRequest.customer().firstName()+"<><><>"+paymentRequest.customer().lastName());
        paymentClient.requestOrderPayment(paymentRequest);
        System.out.println("______|||||||||after payment||||________________");

        //send the order confirmation
       orderProducer.sendOrderConfirmation(
               new OrderConfirmation(
                       request.reference(),
                       request.amount(),
                       request.paymentMethod(),
                       customer,
                       purchasedProducts

               )
       );

        return order.getId();
    }

    public List<OrderResponse> findAll() {
        return repository.findAll()
                .stream()
                .map(mapper::fromOrder)
                .collect(Collectors.toList());
    }

    public OrderResponse findById(Integer orderId) {

        return repository.findById(orderId)
                .map(mapper::fromOrder)
                .orElseThrow(()->new EntityNotFoundException("no order found with id "+orderId));

    }
}
