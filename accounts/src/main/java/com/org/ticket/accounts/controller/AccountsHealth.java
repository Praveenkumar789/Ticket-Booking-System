package com.org.ticket.accounts.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class AccountsHealth {
    @GetMapping("/")
    public String hello(){
        return "hello from Accounts";
    }
}
