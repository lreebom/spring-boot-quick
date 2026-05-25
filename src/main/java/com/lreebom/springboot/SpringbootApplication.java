package com.lreebom.springboot;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@SpringBootApplication
@RestController
@RequestMapping("/index")
@MapperScan("com.lreebom.springboot.mapper")
public class SpringbootApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringbootApplication.class, args);
    }

//    @GetMapping
//    public String index() {
//        return "Hello Spring Boot!";
//    }

    @GetMapping("/{id}")
    public String getById(@PathVariable String id) {
        return "You requested ID: " + id;
    }

    @GetMapping
    public String getByQueryParam(@RequestParam String id, @RequestParam String name) {
        return "You requested ID: " + id + " and Name: " + name;
    }

    @PostMapping
    public String create(@RequestBody Map<String, String> map) {
        System.out.println("Received data: " + map);
        return "Data received successfully!";
    }
}
