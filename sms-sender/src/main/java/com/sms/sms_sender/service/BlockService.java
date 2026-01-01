package com.sms.sms_sender.service;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class BlockService {

    private final StringRedisTemplate redisTemplate;

    public BlockService(StringRedisTemplate redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public boolean isBlocked(String userId) {
        // Ensure this prefix matches exactly how you store data in Redis
        String key = "blocked:" + userId;
        Boolean exists = redisTemplate.hasKey(key);
        
        System.out.println("Checking Redis Key: " + key + " | Blocked: " + exists);
        
        return Boolean.TRUE.equals(exists);
    }
}