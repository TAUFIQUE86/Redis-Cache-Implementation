package com.rediscache.service;


import com.rediscache.entity.User;
import org.jspecify.annotations.NonNull;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.Map;

@Service
public class UserService {
    HashOperations<String, Long, User> opsforhash = null;

    public UserService(RedisTemplate<String, User> redisTemplate) {
        this.opsforhash = redisTemplate.opsForHash();

    }


    public String addUser(User user) {

        opsforhash.put("USERS", user.getId(), user);
        return "user Added";


    }


    public User getUser(Long userId) {
        return opsforhash.get("USER", userId);

    }

    public Collection<User> getAllUser() {

        Map<@NonNull Long, User> entrie = opsforhash.entries("USER");
        return entrie.values();
    }
}
