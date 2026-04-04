package com.example.lab2.service.impl;

import com.example.lab2.reader.JsonDataReader;
import com.example.lab2.service.DataExtractorService;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Files;

@Service("json")
public class JsonExtractorService implements DataExtractorService {

    @Override
    public String extract(String data, String path) {
        try {
            // создаём временный файл
            File temp = File.createTempFile("data", ".json");
            Files.writeString(temp.toPath(), data);

            JsonDataReader reader = new JsonDataReader();
            return reader.getValue(temp.getAbsolutePath(), path);

        } catch (Exception e) {
            return null;
        }
    }
}