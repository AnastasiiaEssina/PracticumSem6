package com.example.lab2.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class DataProcessingService {

    private final Map<String, DataExtractorService> services;

    public DataProcessingService(Map<String, DataExtractorService> services) {
        this.services = services;
    }

    public String process(String type, String data, String path) {

        DataExtractorService service = services.get(type);

        if (service == null) {
            throw new RuntimeException("Unsupported type");
        }

        return service.extract(data, path);
    }
}