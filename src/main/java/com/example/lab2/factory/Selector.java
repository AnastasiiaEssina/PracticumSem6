package com.example.lab2.factory;

public class Selector {

    public static DataReaderFactory getFactory(String filePath) {

        if (filePath.endsWith(".json")) {
            return new JsonDataReaderFactory();
        } else if (filePath.endsWith(".xml")) {
            return new XmlDataReaderFactory();
        } else if (filePath.endsWith(".yaml") || filePath.endsWith(".yml")) {
            return new YamlDataReaderFactory();
        }

        throw new IllegalArgumentException("Unsupported format");
    }
}
