package com.pm.Analytics_service;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootTest
class AnalyticsServiceApplicationTests {

	private final RedisTemplate<String, Object> redisTemplate = Mockito.mock(RedisTemplate.class);


	@Test
	void contextLoads() {
	}

}
