package com.banking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
public class BankingApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankingApplication.class, args);
    }

    @GetMapping("/")
    public String home() {
        return "<h1>Welcome to Online Banking</h1>"
             + "<h2>CI/CD Deployment Successful!</h2>"
             + "<p>Banking Application is Running.</p>";
    }

    @GetMapping("/account")
    public String account() {
        return "Demo Account: XXXX1234";
    }

    @GetMapping("/balance")
    public String balance() {
        return "Demo Balance: Rs. 10000";
    }
}