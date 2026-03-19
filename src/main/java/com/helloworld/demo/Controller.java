package com.helloworld.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/hello")
    public String sayHello(){
        return "Hello , your AWS is setup";
    }

    @GetMapping("/health")
    public String healthCheck(){
        return "looking fine";
    }
}
