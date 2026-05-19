package com.pokedex.cache;

import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.concurrent.TimeUnit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCache;
import org.springframework.cache.support.SimpleCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

@Configuration
@EnableScheduling
public class CacheConfig {

    private static final Logger log = LoggerFactory.getLogger(CacheConfig.class);

    public static final String POKEMON_CACHE = "pokemon";
    public static final String POKEMON_LIST_CACHE = "pokemonList";
    public static final String EVOLUTION_CACHE = "evolution";

    private CacheManager cacheManagerRef;

    @Bean
    public CacheManager cacheManager() {
        SimpleCacheManager manager = new SimpleCacheManager();
        manager.setCaches(java.util.List.of(
                buildCache(POKEMON_CACHE, 10, TimeUnit.MINUTES, 100),
                buildCache(POKEMON_LIST_CACHE, 60, TimeUnit.MINUTES, 5),
                buildCache(EVOLUTION_CACHE, 30, TimeUnit.MINUTES, 100)));
        manager.initializeCaches();
        this.cacheManagerRef = manager;
        return manager;
    }

    private CaffeineCache buildCache(String name, long ttl, TimeUnit unit, long maxSize) {
        com.github.benmanes.caffeine.cache.Cache<Object, Object> nativeCache = Caffeine.newBuilder()
                .expireAfterWrite(ttl, unit)
                .maximumSize(maxSize)
                .recordStats()
                .removalListener((key, value, cause) ->
                        log.debug("Cache eviction [{}]: key={}, cause={}", name, key, cause))
                .build();
        return new CaffeineCache(name, nativeCache);
    }

    @Scheduled(fixedRate = 300_000)
    public void logCacheStats() {
        if (cacheManagerRef == null) {
            return;
        }
        cacheManagerRef.getCacheNames().forEach(cacheName -> {
            var cache = cacheManagerRef.getCache(cacheName);
            if (cache instanceof CaffeineCache caffeineCache) {
                var stats = caffeineCache.getNativeCache().stats();
                log.info(
                        "Cache stats [{}]: size={}, hits={}, misses={}, hitRate={}",
                        cacheName,
                        caffeineCache.getNativeCache().estimatedSize(),
                        stats.hitCount(),
                        stats.missCount(),
                        String.format("%.2f%%", stats.hitRate() * 100));
            }
        });
    }
}
