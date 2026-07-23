package org.example.codextest.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ApiControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void helloReturnsGreetingForAvailableUser() throws Exception {
        mockMvc.perform(get("/hello").param("name", "김영빈"))
                .andExpect(status().isOk())
                .andExpect(content().string("김영빈 님 안녕하세요~"));
    }

    @Test
    void helloReturnsUnavailableMessageForUnknownUser() throws Exception {
        mockMvc.perform(get("/hello").param("name", "테스트사용자"))
                .andExpect(status().isOk())
                .andExpect(content().string("이용할 수 없는 사용자입니다~"));
    }

    @Test
    void byeReturnsFarewellForAvailableUser() throws Exception {
        mockMvc.perform(get("/bye").param("name", "양희주"))
                .andExpect(status().isOk())
                .andExpect(content().string("안녕하가세요~"));
    }

    @Test
    void byeReturnsUnavailableMessageForUnknownUser() throws Exception {
        mockMvc.perform(get("/bye").param("name", "테스트사용자"))
                .andExpect(status().isOk())
                .andExpect(content().string("이용할 수 없는 사용자입니다~"));
    }

    @Test
    void hiReturnsAgeForAgeAtMostOneHundred() throws Exception {
        mockMvc.perform(get("/hi").param("name", "김영빈").param("age", "100"))
                .andExpect(status().isOk())
                .andExpect(content().string("김영빈님의 나이는 100 입니다"));
    }

    @Test
    void hiReturnsMessageForAgeOverOneHundred() throws Exception {
        mockMvc.perform(get("/hi").param("name", "김영빈").param("age", "101"))
                .andExpect(status().isOk())
                .andExpect(content().string("나이가 너무 많습니다"));
    }
}
