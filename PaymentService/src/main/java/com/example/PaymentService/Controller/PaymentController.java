package com.example.PaymentService.Controller;

import com.example.PaymentService.Event.OrderCreatedEvent;
import com.example.PaymentService.Service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentController {
    @Autowired
    private PaymentService paymentService;
    @GetMapping("/get")
    public OrderCreatedEvent getPay(){
        return paymentService.getEvent();
    }
}
