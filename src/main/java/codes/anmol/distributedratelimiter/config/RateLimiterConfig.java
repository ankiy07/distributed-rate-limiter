package codes.anmol.distributedratelimiter.config;

import codes.anmol.distributedratelimiter.service.RateLimiter;
import codes.anmol.distributedratelimiter.service.impl.FixedWindowRateLimiter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.RedisTemplate;

@Configuration
public class RateLimiterConfig {

    @Bean("fixedWindowRateLimiter")
    public RateLimiter fixedWindowRateLimiter(RedisTemplate<String, Long> redisTemplate) {
        return new FixedWindowRateLimiter(redisTemplate);
    }
}
