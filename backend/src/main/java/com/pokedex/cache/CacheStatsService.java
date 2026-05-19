package com.pokedex.cache;

import java.util.HashMap;
import java.util.Map;
import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;
import org.springframework.cache.caffeine.CaffeineCache;
import org.springframework.stereotype.Service;

@Service
public class CacheStatsService {

    private final CacheManager cacheManager;

    public CacheStatsService(CacheManager cacheManager) {
        this.cacheManager = cacheManager;
    }

    public Map<String, Object> getCacheStats() {
        Map<String, Object> stats = new HashMap<>();
        addCacheStat(stats, CacheConfig.POKEMON_CACHE, "pokemonCacheSize");
        addCacheStat(stats, CacheConfig.POKEMON_LIST_CACHE, "pokemonListCacheSize");
        addCacheStat(stats, CacheConfig.EVOLUTION_CACHE, "evolutionCacheSize");
        return stats;
    }

    private void addCacheStat(Map<String, Object> stats, String cacheName, String key) {
        Cache cache = cacheManager.getCache(cacheName);
        if (cache instanceof CaffeineCache caffeineCache) {
            stats.put(key, caffeineCache.getNativeCache().estimatedSize());
            stats.put(key + "HitRate", caffeineCache.getNativeCache().stats().hitRate());
        } else {
            stats.put(key, 0);
        }
    }

    public boolean isCached(String cacheName, Object key) {
        Cache cache = cacheManager.getCache(cacheName);
        if (cache == null) {
            return false;
        }
        return cache.get(key) != null;
    }
}
