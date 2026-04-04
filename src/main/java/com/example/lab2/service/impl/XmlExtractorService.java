package com.example.lab2.service.impl;

import com.example.lab2.reader.XmlDataReader;
import com.example.lab2.service.DataExtractorService;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.file.Files;

@Service("xml")
public class XmlExtractorService implements DataExtractorService {

    @Override
    public String extract(String data, String path) {
        try {
            File temp = File.createTempFile("data", ".xml");
            Files.writeString(temp.toPath(), data);

            XmlDataReader reader = new XmlDataReader();
            return reader.getValue(temp.getAbsolutePath(), path);

        } catch (Exception e) {
            return null;
        }
    }
}