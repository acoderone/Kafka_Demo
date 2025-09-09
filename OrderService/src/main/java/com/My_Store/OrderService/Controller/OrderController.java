package com.My_Store.OrderService.Controller;

import com.My_Store.OrderService.Event.OrderCreatedEvent;
import com.My_Store.OrderService.Model.Order;
import com.My_Store.OrderService.Service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/orders")
public class OrderController {
    private final OrderService orderService;
    
    public OrderController(OrderService orderService){
        this.orderService=orderService;
    }
    @PostMapping("/create")
    public ResponseEntity<OrderCreatedEvent> createOrder(@RequestBody Order order){
        OrderCreatedEvent orderCreated= orderService.createOrder(order);
        return ResponseEntity.status(200).body(orderCreated);
    }
}
