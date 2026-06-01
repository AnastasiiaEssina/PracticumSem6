package ru.omstu.figprogwork.db;

import com.example.lab2.cache.RequestCacheService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class CacheCleanupScheduler {

    private static final Logger log = LoggerFactory.getLogger(CacheCleanupScheduler.class);
    private static final long CACHE_TTL_SECONDS = 60;

    private final RequestCacheService cacheService;

    public CacheCleanupScheduler(RequestCacheService cacheService) {
        this.cacheService = cacheService;
    }

    @Scheduled(fixedRate = 30_000)
    public void deleteExpiredEntries() {
        try {
            int deleted = cacheService.deleteOlderThanSeconds(CACHE_TTL_SECONDS);
            log.info("Deleted {} expired cache entries", deleted);
        } catch (RuntimeException exception) {
            log.error("Failed to delete expired cache entries", exception);
        }
    }

    @Scheduled(cron = "0 0 0 * * SUN")
    public void clearCacheEverySunday() {
        try {
            cacheService.clear();
            log.info("Cleared cache by weekly schedule");
        } catch (RuntimeException exception) {
            log.error("Failed to clear cache by weekly schedule", exception);
        }
    }
}
