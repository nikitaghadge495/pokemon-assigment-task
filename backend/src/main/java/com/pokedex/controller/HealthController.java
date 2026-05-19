package com.pokedex.controller;

import com.pokedex.cache.CacheStatsService;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    private final CacheStatsService cacheStatsService;

    public HealthController(CacheStatsService cacheStatsService) {
        this.cacheStatsService = cacheStatsService;
    }

    @GetMapping("/health")
    public Map<String, Object> health() {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", "ok");
        response.put("cacheStats", cacheStatsService.getCacheStats());
        return response;
    }
}
