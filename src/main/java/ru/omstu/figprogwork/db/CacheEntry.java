package ru.omstu.figprogwork.db;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "request_cache")
public class CacheEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // база сама генерирует значение
    private Long id;

    @Column(name = "cache_key", nullable = false, unique = true, length = 512)
    private String cacheKey;

    @Column(name = "request_type")
    private String requestType;

    @Lob
    @Column(name = "request_data") // Данные запроса
    private String requestData;

    @Column(name = "request_path")
    private String requestPath;

    @Lob
    @Column(name = "response_value") // результат
    private String responseValue;

    @Column(name = "created_at", nullable = false) // время создания
    private LocalDateTime createdAt;

    protected CacheEntry() {
    }
    // осн конструктор
    public CacheEntry(String cacheKey, String requestType, String requestData, String requestPath, String responseValue) {
        this.cacheKey = cacheKey;
        this.requestType = requestType;
        this.requestData = requestData;
        this.requestPath = requestPath;
        this.responseValue = responseValue;
    }

    @PrePersist
    void prePersist() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }

    public String getResponseValue() {
        return responseValue;
    }

    public void setResponseValue(String responseValue) {
        this.responseValue = responseValue;
    } // Позволяет изменить результат
}
