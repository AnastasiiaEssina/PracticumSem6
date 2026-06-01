package com.example.lab2.reader;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.assertj.core.api.Assertions.assertThat;

// проверяет, что JSON-файл правильно читается и по пути можно достать нужное значение
class JsonDataReaderTest {

    @TempDir
    Path tempDir;

    @Test
    void parsesJsonValueByPath() throws Exception {
        Path file = tempDir.resolve("data.json");
        Files.writeString(file, """
                {
                  "user": {
                    "name": "Alex",
                    "skills": ["Java", "SQL"]
                  }
                }
                """);

        String value = new JsonDataReader().getValue(file.toString(), "user/skills/[1]");

        assertThat(value).isEqualTo("SQL");
    }
}
