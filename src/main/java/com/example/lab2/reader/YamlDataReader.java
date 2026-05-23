package com.example.lab2.reader;

import com.example.lab2.util.PathParser;
import org.yaml.snakeyaml.Yaml;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.List;
import java.util.Map;

public class YamlDataReader implements DataReader {

    @Override
    public String getValue(String filePath, String fieldPath) {
        try (InputStream inputStream = new FileInputStream(filePath)) {
            Object current = new Yaml().load(inputStream);

            for (String part : PathParser.parse(fieldPath)) {
                int index = PathParser.getIndex(part);

                if (index != -1) {
                    if (!(current instanceof List<?> list) || index >= list.size()) {
                        return null;
                    }
                    current = list.get(index);
                } else {
                    if (!(current instanceof Map<?, ?> map)) {
                        return null;
                    }
                    current = map.get(part);
                }

                if (current == null) {
                    return null;
                }
            }

            return String.valueOf(current);
        } catch (Exception e) {
            return null;
        }
    }
}
