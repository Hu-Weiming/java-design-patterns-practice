package com.huweiming.patterns.decorator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DecoratorTest {

    @Test
    void shouldWriteAndReadWithEncryption() {
        DataSource source = new EncryptionDecorator(new FileDataSource("test.dat"));
        source.writeData("Hello World");
        assertEquals("Hello World", source.readData());
    }

    @Test
    void shouldStackDecorators() {
        DataSource source = new CompressionDecorator(
                new EncryptionDecorator(
                        new FileDataSource("test.dat")));
        source.writeData("Stacked decorators test");
        assertEquals("Stacked decorators test", source.readData());
    }

    @Test
    void plainDataSourceShouldWork() {
        FileDataSource source = new FileDataSource("plain.txt");
        source.writeData("plain text");
        assertEquals("plain text", source.readData());
        assertEquals("plain.txt", source.getFilename());
    }
}
