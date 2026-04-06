package com.rediscache.config;

import com.rediscache.entity.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.jedis.JedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.GenericToStringSerializer;
import org.springframework.data.redis.serializer.JacksonJsonRedisSerializer; // Updated Import
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {

    @Bean
    JedisConnectionFactory jedisConnectionFactory() {
        JedisConnectionFactory jds = new JedisConnectionFactory();
//        jds.setHostName("localhost");
//        jds.setPort(6379);
        return jds;
    }

    @Bean
    public RedisTemplate<String, User> redisTemplate(JedisConnectionFactory factory) {
        RedisTemplate<String, User> template = new RedisTemplate<>();
        template.setConnectionFactory(factory);

        // 1. Main Key is a String ("USERS")
        template.setKeySerializer(new StringRedisSerializer());

        // 2. Hash Key (The fix for Long ID)
        // This serializer converts any Type (Long, Integer) to a String safely
        template.setHashKeySerializer(new GenericToStringSerializer<>(Object.class));

        // 3. Value Serializer (The User Object as JSON)
        JacksonJsonRedisSerializer<User> userSerializer = new JacksonJsonRedisSerializer<>(User.class);
        template.setValueSerializer(userSerializer);
        template.setHashValueSerializer(userSerializer);

        template.afterPropertiesSet();
        return template;
    }
}