package com.example.store;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration

public class appConfig {

    @Value("${payment-gateway:stripe}")
    private String paymentGateway;

    @Bean
    public paymentService stripe(){
        return new StripePaymentService();
    }

    @Bean

    public paymentService paypal(){
        return new PayPalPaymentService();
    }

    @Bean
    public orderService OrderService(){
        if(paymentGateway.equals("stripe")){
            return new orderService(stripe());
        }
        return new orderService(paypal());
    }
}
