package com.binder.mymarket.controller;

import com.binder.mymarket.service.testService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class testServiceController {
    private final testService testService;

    @GetMapping("/test")
    public Map<String, Object> testService() {
        return testService.getUserData();
    }
}
