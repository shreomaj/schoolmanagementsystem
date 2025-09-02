package com.stdmanagment.school.config;
import org.springframework.cache.jcache.JCacheCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.cache.Caching;
import javax.cache.spi.CachingProvider;

@Configuration
public class CacheConfig {

    @Bean
    public org.springframework.cache.CacheManager cacheManager() throws Exception {
        CachingProvider provider = Caching.getCachingProvider();
        javax.cache.CacheManager jcacheManager = provider.getCacheManager(
                getClass().getResource("/ehcache.xml").toURI(),
                getClass().getClassLoader()
        );
        return new JCacheCacheManager(jcacheManager);
    }
}
