package com.huweiming.patterns.proxy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProxyTest {

    @Test
    void proxyShouldNotLoadImageUntilDisplay() {
        ImageProxy proxy = new ImageProxy("photo.jpg");
        assertFalse(proxy.isLoaded());
        assertEquals("photo.jpg", proxy.getFilename());

        proxy.display();
        assertTrue(proxy.isLoaded());
    }

    @Test
    void shouldReuseSameImageOnMultipleDisplays() {
        ImageProxy proxy = new ImageProxy("photo.jpg");
        proxy.display();
        proxy.display(); // Should not load again
        assertTrue(proxy.isLoaded());
    }
}
