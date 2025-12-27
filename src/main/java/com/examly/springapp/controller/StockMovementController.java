package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stockmovement")
public class StockMovementController {
     @GetMapping("/{id}")
    public String getstockMovementById(@PathVariable Long id){
        return "StockMovement" + id;
    } 
}
