package com.example.lab2.factory;

import com.example.lab2.reader.DataReader;
import com.example.lab2.reader.JsonDataReader;

public class JsonDataReaderFactory implements DataReaderFactory {

    @Override
    public DataReader createReader() {
        return new JsonDataReader();
    }
}