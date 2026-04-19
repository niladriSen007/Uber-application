package com.uber.Uber.application.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializationContext;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import tools.jackson.databind.ObjectMapper;

import java.time.Duration;

@Configuration
public class RedisConfiguration {

//    public static final Duration CACHE_TTL = Duration.ofMinutes(15);

    /**
     * RedisTemplate configuration with JSON serializer
     */
    @Bean
    public RedisTemplate<String, String> redisTemplate(
            RedisConnectionFactory connectionFactory,
            ObjectMapper objectMapper) {

        RedisTemplate<String, String> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);

//        GenericJacksonJsonRedisSerializer serializer =
//                new GenericJacksonJsonRedisSerializer(objectMapper);

        template.setKeySerializer(new StringRedisSerializer());
        template.setValueSerializer(new StringRedisSerializer());
//        template.setValueSerializer(serializer);
//        template.setHashKeySerializer(new StringRedisSerializer());
//        template.setHashValueSerializer(serializer);

        template.afterPropertiesSet();
        return template;
    }

    /**
     * Redis Cache Manager with TTL and JSON serialization
     */
//    @Bean
//    public RedisCacheManager redisCacheManager(
//            RedisConnectionFactory connectionFactory,
//            ObjectMapper objectMapper) {
//
//        GenericJacksonJsonRedisSerializer serializer =
//                new GenericJacksonJsonRedisSerializer(objectMapper);
//
//        RedisCacheConfiguration config =
//                RedisCacheConfiguration.defaultCacheConfig()
////                        .entryTtl(CACHE_TTL)
//                        .serializeValuesWith(
//                                RedisSerializationContext.SerializationPair
//                                        .fromSerializer(serializer)
//                        );
//
//        return RedisCacheManager.builder(connectionFactory)
//                .cacheDefaults(config)
//                .build();
//    }
}
