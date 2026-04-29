package com.shfg.framework.common.config;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.TimeUnit;

/**
 * 缓存配置类
 * 
 * @author SHFG
 * @since 2024-01-01
 */
@Configuration
public class CacheConfig {

    /**
     * Nonce缓存
     * Key: 用户名或用户ID
     * Value: Nonce值
     * 最大容量：10000
     * 过期时间：5分钟
     */
    @Bean
    public Cache<String, String> nonceCache() {
        return Caffeine.newBuilder()
                .maximumSize(10000)
                .expireAfterWrite(5, TimeUnit.MINUTES)
                .build();
    }
}
