package com.escuelaing.edo;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Random;

@RestController
public class ProxyController {

    private final String EC2_1 = "http://ec2-18-205-190-37.compute-1.amazonaws.com:8080/topdown";
    private final String EC2_2 = "http://ec2-98-94-18-250.compute-1.amazonaws.com:8080/topdown";

    private final RestTemplate restTemplate = new RestTemplate();
    private final Random random = new Random();

    @GetMapping("/topdown")
    public String proxyTopdown(@RequestParam double n1, @RequestParam double n2) {

        String targetUrl = random.nextBoolean() ? EC2_1 : EC2_2;

        String fullUrl = targetUrl + "?n1=" + n1 + "&n2=" + n2;

        return restTemplate.getForObject(fullUrl, String.class);
    }
}