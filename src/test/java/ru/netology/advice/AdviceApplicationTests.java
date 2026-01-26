package ru.netology.advice;

import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.wait.strategy.Wait;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.NONE,
        classes = AdviceApplication.class
)
@Testcontainers
class DemoApplicationTests {

    // Контейнеры
    static GenericContainer<?> devApp = new GenericContainer<>("devapp")
            .withExposedPorts(8080)
            .waitingFor(Wait.forHttp("/profile").forPort(8080).forStatusCode(200))
            .withStartupTimeout(Duration.ofSeconds(60));

    static GenericContainer<?> prodApp = new GenericContainer<>("prodapp")
            .withExposedPorts(8081)
            .waitingFor(Wait.forHttp("/profile").forPort(8081).forStatusCode(200))
            .withStartupTimeout(Duration.ofSeconds(60));

    @BeforeAll
    static void setUp() {
        devApp.start();
        prodApp.start();
    }

    @AfterAll
    static void tearDown() {
        devApp.stop();
        prodApp.stop();
    }

    @Test
    void devProfileShouldReturnDevMessage() {
        Integer mappedPort = devApp.getMappedPort(8080);
        TestRestTemplate restTemplate = new TestRestTemplate();
        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:" + mappedPort + "/profile",
                String.class
        );
        assertEquals("Current profile is dev", response.getBody());
    }

    @Test
    void prodProfileShouldReturnProdMessage() {
        Integer mappedPort = prodApp.getMappedPort(8081);
        TestRestTemplate restTemplate = new TestRestTemplate();
        ResponseEntity<String> response = restTemplate.getForEntity(
                "http://localhost:" + mappedPort + "/profile",
                String.class
        );
        assertEquals("Current profile is production", response.getBody());
    }
}