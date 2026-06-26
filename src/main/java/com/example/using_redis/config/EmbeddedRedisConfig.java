package com.example.using_redis.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import redis.embedded.RedisServer;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Configuration
public class EmbeddedRedisConfig {

    private RedisServer redisServer;

    public EmbeddedRedisConfig() {
        this.redisServer = new RedisServer(6379);
    }

    @PostConstruct
    public void startRedis() {
        redisServer.start();
        System.out.println(">>> Embedded Redis started on port 6379");
    }

    @PreDestroy
    public void stopRedis() {
        redisServer.stop();
        System.out.println(">>> Embedded Redis stopped");
    }
}