package com.example.demo.controller;

import com.example.demo.service.LoggingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @Autowired
    private LoggingService loggingService;

    @GetMapping("/test-log")
    public String testLog() {

        loggingService.log(
                "backend",
                "info",
                "service",
                "Testing logging middleware"
        );

        return "Log Sent Successfully";
    }
}