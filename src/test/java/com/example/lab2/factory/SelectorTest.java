package com.example.lab2.factory;

import com.example.lab2.reader.JsonDataReader;
import com.example.lab2.reader.XmlDataReader;
import com.example.lab2.reader.YamlDataReader;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class SelectorTest {

    @Test
    void selectsReaderFactoryByFileExtension() {
        assertThat(Selector.getFactory("data.json").createReader()).isInstanceOf(JsonDataReader.class);
        assertThat(Selector.getFactory("data.xml").createReader()).isInstanceOf(XmlDataReader.class);
        assertThat(Selector.getFactory("data.yaml").createReader()).isInstanceOf(YamlDataReader.class);
        assertThat(Selector.getFactory("data.yml").createReader()).isInstanceOf(YamlDataReader.class);
    }
}
