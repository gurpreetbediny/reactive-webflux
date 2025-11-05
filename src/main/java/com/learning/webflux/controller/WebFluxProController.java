package com.learning.webflux.controller;

import com.learning.webflux.Customer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1")
public class WebFluxProController {

    @GetMapping("/getCustomerDetails")
    public ResponseEntity<Customer> getCustomerDetails(){

        Customer customer = new Customer(33,99);
        System.out.println(customer.toString());
        System.out.println(customer.tenure());
        return ResponseEntity.ok(customer);
    }

    @PostMapping("/save")
    public ResponseEntity<?> save(){
        Customer customer = new Customer(232,847);

        return ResponseEntity.ok(customer);
    }
}
