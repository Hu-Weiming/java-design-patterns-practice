package com.huweiming.patterns.singleton;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SingletonTest {

    @BeforeEach
    void setUp() {
        DatabaseConnection.resetInstance();
    }

    @Test
    void shouldReturnSameInstance() {
        DatabaseConnection conn1 = DatabaseConnection.getInstance();
        DatabaseConnection conn2 = DatabaseConnection.getInstance();
        assertSame(conn1, conn2);
    }

    @Test
    void shouldConnectAndDisconnect() {
        DatabaseConnection conn = DatabaseConnection.getInstance();
        assertFalse(conn.isConnected());

        conn.connect();
        assertTrue(conn.isConnected());

        conn.disconnect();
        assertFalse(conn.isConnected());
    }

    @Test
    void enumSingletonShouldStoreProperties() {
        AppConfig.INSTANCE.setProperty("app.name", "DesignPatterns");
        assertEquals("DesignPatterns", AppConfig.INSTANCE.getProperty("app.name"));
        assertEquals("default", AppConfig.INSTANCE.getProperty("missing", "default"));
    }
}
