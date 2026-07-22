package org.example.codextest.service;

import org.springframework.stereotype.Service;

@Service
public class ByeService {

    public String bye(String name) {
        if (!name.equals("김영빈") && !name.equals("양희주")) {
            return "이용할 수 없는 사용자입니다~";
        }

        return "안녕하가세요~";
    }
}
