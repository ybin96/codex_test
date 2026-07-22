package org.example.codextest.controller;

import lombok.RequiredArgsConstructor;
import org.example.codextest.service.HelloService;
import org.example.codextest.service.HiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class HelloController {
    private final HelloService helloService;
    private final HiService hiService;

    @GetMapping("/hello")
    public String hello(@RequestParam String name) {
        return helloService.greet(name);
    }

    @GetMapping("/hi")
    public String hi(@RequestParam String name, @RequestParam int age) {
        return hiService.greet(name, age);
    }

    @GetMapping("/hihi")
    public String hihi() {
        return "하이하아";
    }
}
