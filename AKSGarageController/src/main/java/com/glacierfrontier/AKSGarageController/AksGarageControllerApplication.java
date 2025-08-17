package com.glacierfrontier.AKSGarageController;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
public class AksGarageControllerApplication {
    public static void main(String[] args) {
        SpringApplication.run(AksGarageControllerApplication.class, args);
    }
}

@RestController
class HelloController {
    @GetMapping("/hello")
    String hello() { return "hello"; }
}

