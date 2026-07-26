package com.ms.service1.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.ms.service1.config.FeignClientCustom;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/s1")
public class Controller {

    @Value("${message:defaultValue}")
    private String message;

    @Autowired
    private DiscoveryClient discoveryClient;

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private FeignClientCustom feignClient;
    
    @GetMapping("/consul-config")
    public String consulConfig() {
        return message;
    }

    @GetMapping("/service-discovery")
    public String serviceDiscovery() {
        List<ServiceInstance> list = discoveryClient.getInstances("service2");
        if(list != null && !list.isEmpty()) {
            return list.getFirst().getUri().toString();
        } else {
            return "No instance found!";
        }
    }

    @GetMapping("/load-balance")
    public String loadBalance() {
        String url = "http://service2/s2/instance-id";
        return restTemplate.getForObject(url, String.class);
    }
    
    @GetMapping("/resilience")
    @CircuitBreaker(name = "service2", fallbackMethod = "resilienceFallback")
    public String resilience(@RequestParam int num) throws Exception {
        if(num == 1) {
            throw new Exception();
        } else {
            return "Main resilience method";
        }
    }

    public String resilienceFallback(Throwable t) {
        return "Fallback method";
    }

    @GetMapping("/feign-client")
    public String feignClient() {
        return feignClient.instanceId();
    }
    
    
    
}
