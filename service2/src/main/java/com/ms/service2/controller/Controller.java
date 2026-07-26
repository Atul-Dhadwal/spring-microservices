package com.ms.service2.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/s2")
public class Controller {

    @Value("${instanceId:defaultValue}")
    private String instanceId;
    
    @GetMapping("/instance-id")
    public String instanceId() {
        return instanceId;
    }
    
}
