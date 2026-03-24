package com.example.autowiring.service;

import org.springframework.stereotype.Service;

@Service
public class PaymentService 
{
    public String processPayment()
    {
        return "Payment processed successfully";
    }
}