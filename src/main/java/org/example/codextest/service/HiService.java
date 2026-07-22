package org.example.codextest.service;

import org.springframework.stereotype.Service;

@Service
public class HiService {

    public String greet(String name, int age) {
        if (age > 100) {
            return "나이가 너무 많습니다";
        }

        return name + "님의 나이는 " + age + " 입니다";
    }
}
