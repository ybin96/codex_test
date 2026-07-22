package org.example.codextest.service;

import org.springframework.stereotype.Service;

@Service
public class HelloService {

    public String greet(String name) {
        if (!name.equals("김영빈") && !name.equals("양희주")) {
            return "이용할 수 없는 사용자입니다~";
        }

        return name + " 님 안녕하세요~";
    }
}
