package com.example.lab2.factory;

import com.example.lab2.reader.DataReader;

    public interface DataReaderFactory {
        DataReader createReader();
    }