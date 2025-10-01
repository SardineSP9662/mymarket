package com.binder.mymarket.service.impl;

import com.binder.mymarket.service.testService;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class testServiceImpl implements testService {

    @Override
    public Map<String, Object> getUserData() {

        Map<String, Object> userData = new HashMap<>();

        userData.put("name", "이규정");
        userData.put("age", "30");
        userData.put("phone", "010-9756-2113");

        return userData;
    }
}
