package com.example.lab2.reader;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;

import static org.assertj.core.api.Assertions.assertThat;

class XmlDataReaderTest {

    @TempDir
    Path tempDir;

    @Test
    void parsesXmlValueByPath() throws Exception {
        Path file = tempDir.resolve("data.xml");
        Files.writeString(file, """
                <?xml version="1.0" encoding="UTF-8" ?>
                <root>
                    <user>
                        <name>Alex</name>
                    </user>
                    <user>
                        <name>Bob</name>
                    </user>
                </root>
                """);

        String value = new XmlDataReader().getValue(file.toString(), "user/[1]/name");

        assertThat(value).isEqualTo("Bob");
    }
}
