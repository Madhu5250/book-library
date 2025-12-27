package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/stockentry")
public class StockEntryController {
    @GetMapping("/{id}")
    public String getstockEntryById(@PathVariable Long id){
        return "StockEntry" + id;
    } 
}
