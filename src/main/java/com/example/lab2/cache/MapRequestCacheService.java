package com.example.lab2.cache;

import com.example.lab2.dto.ExtractRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class MapRequestCacheService implements RequestCacheService {

    private static final Logger log = LoggerFactory.getLogger(MapRequestCacheService.class);

    private final Map<String, CachedValue> cache = new ConcurrentHashMap<>();
    private final AtomicInteger hitCount = new AtomicInteger();

    @Override
    public boolean contains(ExtractRequest request) {
        String key = buildKey(request);
        boolean contains = cache.containsKey(key);

        if (contains) {
            log.info("Map cache contains result for key {}", key);
        } else {
            log.info("Map cache does not contain result for key {}", key);
        }

        return contains;
    }

    @Override
    public String get(ExtractRequest request) {
        String key = buildKey(request);
        hitCount.incrementAndGet();
        log.info("Map cache hit for key {}", key);
        return cache.get(key).value();
    }

    @Override
    public void put(ExtractRequest request, String value) {
        String key = buildKey(request);
        cache.put(key, new CachedValue(value, Instant.now()));
        log.info("Saved result to map cache for key {}", key);
    }

    @Override
    public int size() {
        return cache.size();
    }

    @Override
    public int getHitCount() {
        return hitCount.get();
    }

    @Override
    public void clear() {
        cache.clear();
        hitCount.set(0);
    }

    @Override
    public int deleteOlderThanSeconds(long seconds) {
        Instant threshold = Instant.now().minusSeconds(seconds);
        int before = cache.size();
        cache.entrySet().removeIf(entry -> entry.getValue().createdAt().isBefore(threshold));
        return before - cache.size();
    }

    private String buildKey(ExtractRequest request) {
        return Objects.toString(request.type, "")
                + "|"
                + Objects.toString(request.data, "")
                + "|"
                + Objects.toString(request.path, "");
    }

    private record CachedValue(String value, Instant createdAt) {
    }
}
