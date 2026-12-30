package com.example.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/inventory")
public class InventoryController {
    @Value("${server.port}")
    private String port;
    @GetMapping("/{id}")
    public String checkAvailability(@PathVariable int id){
        System.out.println(port);
        if(id>100) return "out of stock";
        return "Available";
    }
}
