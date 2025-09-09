package com.My_Store.OrderService.Service;

import com.My_Store.OrderService.Event.OrderCreatedEvent;
import com.My_Store.OrderService.Model.Order;
import com.My_Store.OrderService.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
     private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;
     private static final String TOPIC="orders";
    @Autowired
    public OrderService(OrderRepository orderRepository, KafkaTemplate<String,OrderCreatedEvent>kafkaTemplate){
        this.orderRepository=orderRepository;

        this.kafkaTemplate = kafkaTemplate;
    }

    public OrderCreatedEvent createOrder(Order order){
        OrderCreatedEvent orderCreatedEvent=new OrderCreatedEvent();
        orderCreatedEvent.setOrderId(order.getId());
        orderCreatedEvent.setPrice(order.getPrice());
        orderCreatedEvent.setStatus(order.getStatus());
        orderCreatedEvent.setOrderedAt(new Date());
        orderCreatedEvent.setQuantity(order.getQuantity());
        orderCreatedEvent.setProductId(order.getProductId());
        orderRepository.save(order);
        kafkaTemplate.send(TOPIC,orderCreatedEvent);
        return orderCreatedEvent;
    }

}
