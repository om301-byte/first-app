package com.example.first_app.service;

import com.example.first_app.pojo.AddRequest;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class AddService {

    public int addNumbers(AddRequest request) {
        log.info("Inside AddService | val1={}, val2={}",
                request.getVal1(), request.getVal2());

        return request.getVal1() + request.getVal2();
    }
}
