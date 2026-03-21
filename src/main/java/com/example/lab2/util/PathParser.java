package com.example.lab2.util;

import java.util.ArrayList;
import java.util.List;

public class PathParser {

    public static List<String> parse(String path) {
        String[] parts = path.split("/");
        List<String> result = new ArrayList<>();

        for (String part : parts) {
            if (!part.isEmpty()) {
                result.add(part);
            }
        }
        return result;
    }

    public static int getIndex(String part) {
        if (part.matches("\\[\\d+\\]")) {
            return Integer.parseInt(part.replaceAll("[\\[\\]]", ""));
        }
        return -1;
    }
}