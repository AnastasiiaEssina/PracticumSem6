//запуск
package com.example.lab2;

import com.example.lab2.factory.DataReaderFactory;
import com.example.lab2.factory.Selector;
import com.example.lab2.reader.DataReader;

public class Main {

    public static void main(String[] args) {

        String filePath = "src/main/resources/data.json";
        String fieldPath = "/relation/[1]/name";

        DataReaderFactory factory = Selector.getFactory(filePath);
        DataReader reader = factory.createReader();

        String result = reader.getValue(filePath, fieldPath);

        System.out.println("Result: " + result);
    }
}