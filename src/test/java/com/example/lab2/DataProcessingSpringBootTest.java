package com.example.lab2;

import com.example.lab2.cache.RequestCacheService;
import com.example.lab2.controller.DataExtractorController;
import com.example.lab2.dto.ExtractRequest;
import com.example.lab2.service.DataExtractorService;
import com.example.lab2.service.DataProcessingService;
import com.example.lab2.service.impl.JsonExtractorService;
import com.example.lab2.service.impl.XmlExtractorService;
import com.example.lab2.service.impl.YamlExtractorService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(properties = {
        "debug=false",
        "logging.level.root=INFO"
})
class DataProcessingSpringBootTest {

    @Autowired
    private DataProcessingService dataProcessingService;

    @Autowired
    private DataExtractorController dataExtractorController;

    @Autowired
    private RequestCacheService cacheService;

    @Autowired
    private Map<String, DataExtractorService> extractorServices;

    @BeforeEach
    void setUp() {
        cacheService.clear();
    } // очистка кеша

    // Тест выбора реализации
    @Test
    void selectsExtractorImplementationByRequestType() {
        assertThat(extractorServices.get("json")).isInstanceOf(JsonExtractorService.class);
        assertThat(extractorServices.get("xml")).isInstanceOf(XmlExtractorService.class);
        assertThat(extractorServices.get("yaml")).isInstanceOf(YamlExtractorService.class);
    }

    // проверяет, что DataProcessingService умеет обработать все три формата
    @Test
    void serviceProcessesJsonXmlAndYamlRequests() {
        assertThat(dataProcessingService.process(request(
                "json",
                "{ \"user\": { \"name\": \"Alex\" } }",
                "user/name"
        ))).isEqualTo("Alex");

        assertThat(dataProcessingService.process(request(
                "xml",
                "<root><user><name>Bob</name></user></root>",
                "user/name"
        ))).isEqualTo("Bob");

        assertThat(dataProcessingService.process(request(
                "yaml",
                "user:\n  name: Kate\n  skills:\n    - Java\n    - SQL\n",
                "user/skills/[1]"
        ))).isEqualTo("SQL");
    }

    // подтверждает, что контроллер возвращает корректный ответ
    @Test
    void controllerReturnsExtractedValue() {
        Map<String, String> response = dataExtractorController.extract(request(
                "json",
                "{ \"user\": { \"name\": \"Alex\" } }",
                "user/name"
        ));

        assertThat(response).containsEntry("value", "Alex");
    }

    @Test
    void cacheStoresResultAndReturnsRepeatedRequestFromCache() {
        ExtractRequest request = request(
                "json",
                "{ \"user\": { \"name\": \"Alex\" } }",
                "user/name"
        );

        assertThat(dataProcessingService.process(request)).isEqualTo("Alex");
        assertThat(cacheService.size()).isEqualTo(1);
        assertThat(cacheService.getHitCount()).isZero();

        assertThat(dataProcessingService.process(request)).isEqualTo("Alex");
        assertThat(cacheService.size()).isEqualTo(1);
        assertThat(cacheService.getHitCount()).isEqualTo(1);
    }

    private ExtractRequest request(String type, String data, String path) {
        ExtractRequest request = new ExtractRequest();
        request.type = type;
        request.data = data;
        request.path = path;
        return request;
    }
}
