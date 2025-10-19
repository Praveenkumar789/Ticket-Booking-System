package com.org.ticket.transactions.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class TransactionsHealth {
    @GetMapping("/")
    public String hello(){
        return "hello from Transactions";
    }
}
