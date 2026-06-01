package ru.omstu.figprogwork.db;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.Optional;

public interface CacheEntryRepository extends JpaRepository<CacheEntry, Long> {

    boolean existsByCacheKey(String cacheKey); // генерирует SQL автоматически

    Optional<CacheEntry> findByCacheKey(String cacheKey); // метод ищет запись по ключу

    int deleteByCreatedAtBefore(LocalDateTime threshold); // автоматическая очистки старого кеша
}
