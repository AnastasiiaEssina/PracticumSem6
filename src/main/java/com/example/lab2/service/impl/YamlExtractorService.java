package com.example.lab2.service.impl;

import com.example.lab2.reader.YamlDataReader;
import com.example.lab2.service.DataExtractorService;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Files;

@Service("yaml")
public class YamlExtractorService implements DataExtractorService {

    @Override
    public String extract(String data, String path) {
        try {
            File temp = File.createTempFile("data", ".yaml");
            Files.writeString(temp.toPath(), data);

            YamlDataReader reader = new YamlDataReader();
            return reader.getValue(temp.getAbsolutePath(), path);
        } catch (Exception e) {
            return null;
        }
    }
}
