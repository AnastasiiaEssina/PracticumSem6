package com.example.lab2.reader;

import com.example.lab2.util.PathParser;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.util.List;

public class JsonDataReader implements DataReader {

    @Override
    public String getValue(String filePath, String fieldPath) {
        try {
            ObjectMapper mapper = new ObjectMapper(); //превращает json в дерево объектов
            JsonNode node = mapper.readTree(new File(filePath));

            List<String> path = PathParser.parse(fieldPath);

            for (String part : path) {
                int index = PathParser.getIndex(part);

                if (index != -1) {
                    node = node.get(index); //индекс
                } else {
                    node = node.get(part); //ключ json
                }

                if (node == null) return null;
            }

            return node.asText();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}