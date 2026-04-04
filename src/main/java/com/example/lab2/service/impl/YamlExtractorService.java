package com.example.lab2.service.impl;

import com.example.lab2.service.DataExtractorService;
import org.springframework.stereotype.Service;
import org.yaml.snakeyaml.Yaml;

import java.util.Map;

@Service("yaml")
public class YamlExtractorService implements DataExtractorService {

    @Override
    public String extract(String data, String path) {
        try {
            Yaml yaml = new Yaml();
            Map<String, Object> map = yaml.load(data);

            // пока простая версия (без PathParser)
            return map.toString();

        } catch (Exception e) {
            return null;
        }
    }
}