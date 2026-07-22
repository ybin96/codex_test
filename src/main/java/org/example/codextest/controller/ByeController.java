package org.example.codextest.controller;

import lombok.RequiredArgsConstructor;
import org.example.codextest.service.ByeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class ByeController {
    private final ByeService byeService;

    @GetMapping("/bye")
    public String bye(@RequestParam String name) {
        return byeService.bye(name);
    }
}
