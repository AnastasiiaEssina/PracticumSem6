package com.example.lab2.cache;

import com.example.lab2.dto.ExtractRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class RequestCacheService {

    private static final Logger log = LoggerFactory.getLogger(RequestCacheService.class);

    private final Map<String, String> cache = new ConcurrentHashMap<>();
    private final AtomicInteger hitCount = new AtomicInteger();

    public boolean contains(ExtractRequest request) {
        String key = buildKey(request);
        boolean contains = cache.containsKey(key);

        if (contains) {
            log.info("Cache contains result for key {}", key);
        } else {
            log.info("Cache does not contain result for key {}", key);
        }

        return contains;
    }

    public String get(ExtractRequest request) {
        String key = buildKey(request);
        hitCount.incrementAndGet();
        log.info("Cache hit for key {}", key);
        return cache.get(key);
    }

    public void put(ExtractRequest request, String value) {
        String key = buildKey(request);
        cache.put(key, value);
        log.info("Saved result to cache for key {}", key);
    }

    public int size() {
        return cache.size();
    }

    public int getHitCount() {
        return hitCount.get();
    }

    public void clear() {
        cache.clear();
        hitCount.set(0);
    }

    private String buildKey(ExtractRequest request) {
        return Objects.toString(request.type, "")
                + "|"
                + Objects.toString(request.data, "")
                + "|"
                + Objects.toString(request.path, "");
    }
}
