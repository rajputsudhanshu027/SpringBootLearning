package com.example.store;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;


@Service
public class orderService {
    private paymentService PaymentService;

    public orderService(@Qualifier("stripe") paymentService PaymentService){
        this.PaymentService = PaymentService;
    }

    public void placeOrder(){
        PaymentService.processPayment(10);
    }

    public void setPaymentService(paymentService paymentService) {
        PaymentService = paymentService;
    }
}
