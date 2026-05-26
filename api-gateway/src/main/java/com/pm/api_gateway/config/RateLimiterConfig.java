package com.pm.api_gateway.config;

import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

import java.util.Objects;

@Configuration
public class RateLimiterConfig {

//FOR RATE LIMITER IMPLEMENTATION.
    @Bean
    public KeyResolver ipKeyResolver(){
        // calling this in application.yml
        System.out.println("calling ipKeyResolver!!");
//        return exchange ->
//                Mono.just(exchange.getRequest().getRemoteAddress().getAddress().getHostAddress());

        return exchange -> {
            String ip = Objects.requireNonNull(exchange.getRequest().getRemoteAddress()).getAddress().getHostAddress();
            System.out.println("RateLimiter IP resolved: " + ip); // ← This logs the IP
            return Mono.just(ip);
        };
    }

    // IP = 123.121.3.3  COUNT = 10 (THIS IS EXAMPLE OF KEY VALUE WHICH WILL BE STORED IN THE REDIS CACHE.
}
