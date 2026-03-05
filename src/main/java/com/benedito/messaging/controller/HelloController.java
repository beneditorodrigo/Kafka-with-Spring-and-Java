package com.benedito.messaging.controller;

import com.benedito.messaging.kafka.HelloProducer;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("kafka")
public class HelloController {

    private HelloProducer serviceKafka;

    public HelloController(HelloProducer serviceKafka) {
        this.serviceKafka = serviceKafka;
    }

    @GetMapping("hello/{name}")
    public String hello(@PathVariable("name") String name){
        serviceKafka.sendMessage(name);
        return "OK";
    }
}
