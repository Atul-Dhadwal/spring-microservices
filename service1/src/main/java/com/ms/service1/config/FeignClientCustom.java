package com.ms.service1.config;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "service2")
public interface FeignClientCustom {
    
    @GetMapping("/s2/instance-id")
    public String instanceId();
}
