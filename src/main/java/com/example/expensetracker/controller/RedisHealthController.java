package com.example.expensetracker.controller;

import lombok.RequiredArgsConstructor;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test/redis")
@RequiredArgsConstructor
public class RedisHealthController {

    private final StringRedisTemplate redisTemplate;

    @GetMapping
    public String testRedis() {

        redisTemplate.opsForValue()
                .set("expensex:redis:status", "CONNECTED");

        return redisTemplate.opsForValue()
                .get("expensex:redis:status");
    }
}
