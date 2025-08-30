package com.trading_insight.app.equity.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api")
public class HealthController {

    @GetMapping("/hello")
    public String helloWorld()
    {
        return "Hello World..!!!";

    }
}
