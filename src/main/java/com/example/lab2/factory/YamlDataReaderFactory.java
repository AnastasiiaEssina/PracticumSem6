package com.example.lab2.factory;

import com.example.lab2.reader.DataReader;
import com.example.lab2.reader.YamlDataReader;

public class YamlDataReaderFactory implements DataReaderFactory {

    @Override
    public DataReader createReader() {
        return new YamlDataReader();
    }
}
