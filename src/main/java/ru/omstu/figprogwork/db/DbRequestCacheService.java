package ru.omstu.figprogwork.db;

import com.example.lab2.cache.RequestCacheService;
import com.example.lab2.dto.ExtractRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
// кеш через БД
@Primary
@Service
public class DbRequestCacheService implements RequestCacheService {

    private static final Logger log = LoggerFactory.getLogger(DbRequestCacheService.class);

    private final CacheEntryRepository repository;
    private final AtomicInteger hitCount = new AtomicInteger(); // Сколько раз данные были взяты из кеша

    public DbRequestCacheService(CacheEntryRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public boolean contains(ExtractRequest request) {
        String key = buildKey(request);
        boolean contains = repository.existsByCacheKey(key);

        if (contains) {
            log.info("Database cache contains result for key {}", key);
        } else {
            log.info("Database cache does not contain result for key {}", key);
        }

        return contains;
    }

    @Override
    @Transactional(readOnly = true)
    public String get(ExtractRequest request) { // Получает результат из кеша
        String key = buildKey(request);
        hitCount.incrementAndGet();
        log.info("Database cache hit for key {}", key);
        return repository.findByCacheKey(key)
                .map(CacheEntry::getResponseValue)
                .orElse(null);
    }

    @Override
    @Transactional
    public void put(ExtractRequest request, String value) { // создает новую запись
        String key = buildKey(request);
        CacheEntry entry = repository.findByCacheKey(key)
                .orElseGet(() -> new CacheEntry(key, request.type, request.data, request.path, value));
        entry.setResponseValue(value);
        repository.save(entry);
        log.info("Saved result to database cache for key {}", key);
    }

    @Override
    @Transactional(readOnly = true)
    public int size() {
        return Math.toIntExact(repository.count());
    }

    @Override
    public int getHitCount() {
        return hitCount.get();
    }

    @Override
    @Transactional
    public void clear() {
        repository.deleteAllInBatch();
        hitCount.set(0);
    }

    @Override
    @Transactional
    public int deleteOlderThanSeconds(long seconds) {
        return repository.deleteByCreatedAtBefore(LocalDateTime.now().minusSeconds(seconds));
    }

    private String buildKey(ExtractRequest request) {
        return Objects.toString(request.type, "")
                + "|"
                + Objects.toString(request.data, "")
                + "|"
                + Objects.toString(request.path, "");
    }
}
