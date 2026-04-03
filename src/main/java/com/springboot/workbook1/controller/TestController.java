package com.springboot.workbook1.controller;

import com.springboot.workbook1.service.GreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @Autowired
    private GreetingService greetingService;

    @GetMapping("/greet")
    public void greet(){
        greetingService.greet("홍길동");
    }
}
