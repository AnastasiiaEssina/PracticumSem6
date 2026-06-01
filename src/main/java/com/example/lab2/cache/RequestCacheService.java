package com.example.lab2.cache;

import com.example.lab2.dto.ExtractRequest;

public interface RequestCacheService {

    boolean contains(ExtractRequest request);

    String get(ExtractRequest request);

    void put(ExtractRequest request, String value);

    int size();

    int getHitCount();

    void clear();

    int deleteOlderThanSeconds(long seconds);
}
