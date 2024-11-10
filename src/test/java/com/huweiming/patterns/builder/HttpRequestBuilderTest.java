package com.huweiming.patterns.builder;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HttpRequestBuilderTest {

    @Test
    void shouldBuildSimpleGetRequest() {
        HttpRequest request = new HttpRequest.Builder("https://api.example.com/users")
                .build();

        assertEquals("https://api.example.com/users", request.getUrl());
        assertEquals("GET", request.getMethod());
        assertEquals(30000, request.getTimeout());
    }

    @Test
    void shouldBuildPostRequestWithHeaders() {
        HttpRequest request = new HttpRequest.Builder("https://api.example.com/users")
                .method("POST")
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer token123")
                .body("{\"name\": \"John\"}")
                .timeout(5000)
                .build();

        assertEquals("POST", request.getMethod());
        assertEquals("application/json", request.getHeaders().get("Content-Type"));
        assertEquals("{\"name\": \"John\"}", request.getBody());
        assertEquals(5000, request.getTimeout());
    }

    @Test
    void shouldRejectBlankUrl() {
        assertThrows(IllegalStateException.class, () -> new HttpRequest.Builder("").build());
    }
}
