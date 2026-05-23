package com.example.lab2.service;

import com.example.lab2.cache.RequestCacheService;
import com.example.lab2.dto.ExtractRequest;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class DataProcessingService {

    private final Map<String, DataExtractorService> services;
    private final RequestCacheService cacheService;

    public DataProcessingService(
            Map<String, DataExtractorService> services,
            RequestCacheService cacheService
    ) {
        this.services = services;
        this.cacheService = cacheService;
    }

    public String process(ExtractRequest request) {

        if (cacheService.contains(request)) {
            return cacheService.get(request);
        }

        DataExtractorService service = services.get(request.type);

        if (service == null) {
            throw new RuntimeException("Unsupported type: " + request.type);
        }

        String value = service.extract(request.data, request.path);

        cacheService.put(request, value);

        return value;
    }
}