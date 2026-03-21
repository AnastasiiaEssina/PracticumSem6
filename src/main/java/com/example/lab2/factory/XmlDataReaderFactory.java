package com.example.lab2.factory;

import com.example.lab2.reader.DataReader;
import com.example.lab2.reader.XmlDataReader;

public class XmlDataReaderFactory implements DataReaderFactory {

    @Override
    public DataReader createReader() {
        return new XmlDataReader();
    }
}