package com.example.PaymentService.Service;

import com.example.PaymentService.Event.OrderCreatedEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    OrderCreatedEvent order;
    @KafkaListener(topics = "orders",groupId = "order-service-group")
    public void getPayment(OrderCreatedEvent event){
        System.out.println(event);
        order=event;
    }

    public OrderCreatedEvent getEvent(){
        return order;
    }
}
