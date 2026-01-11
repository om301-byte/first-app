package com.example.first_app.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.first_app.pojo.AddRequest;
import com.example.first_app.service.AddService;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api")
public class AddController {

    @Value("${my.key}")
    private String myKey;

    @PostMapping("/add")
    public int addNumbers(@RequestBody AddRequest request) {

        log.info("Inside AdditionController | request: {}", request);
      

        AddService addService = new AddService(); // 👈 sir-style
        int sum = addService.addNumbers(request);

        log.info("Final Sum = {}", sum);
        return sum;
    }	
    @PostConstruct
    public void inti() {
    	  log.info("=====>Value read from property myKey: {}", myKey); 
    }
}
