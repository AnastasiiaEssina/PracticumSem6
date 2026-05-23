package com.example.lab2.reader;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.assertj.core.api.Assertions.assertThat;

class YamlDataReaderTest {

    @TempDir
    Path tempDir;

    @Test
    void parsesYamlValueByPath() throws Exception {
        Path file = tempDir.resolve("data.yaml");
        Files.writeString(file, """
                user:
                  name: Alex
                  skills:
                    - Java
                    - SQL
                """);

        String value = new YamlDataReader().getValue(file.toString(), "user/skills/[0]");

        assertThat(value).isEqualTo("Java");
    }
}
