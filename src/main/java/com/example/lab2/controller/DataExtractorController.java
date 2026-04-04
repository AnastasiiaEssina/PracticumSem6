package com.example.lab2.controller;

import com.example.lab2.dto.ExtractRequest;
import com.example.lab2.service.DataProcessingService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/data")
public class DataExtractorController {

    private final DataProcessingService service;

    public DataExtractorController(DataProcessingService service) {
        this.service = service;
    }

    @PostMapping("/extract")
    public Map<String, String> extract(@RequestBody ExtractRequest request) {

        try {
            String value = service.process(
                    request.type,
                    request.data,
                    request.path
            );

            return Map.of("value", value);

        } catch (Exception e) {
            return Map.of("error", e.getMessage());
        }
    }
}