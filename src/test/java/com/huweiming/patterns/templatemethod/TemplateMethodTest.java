package com.huweiming.patterns.templatemethod;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TemplateMethodTest {

    @Test
    void csvParserShouldTokenizeCorrectly() {
        DataParser parser = new CsvParser();
        List<String> result = parser.parseData("apple, banana, cherry");
        assertEquals(List.of("apple", "banana", "cherry"), result);
    }

    @Test
    void jsonArrayParserShouldParse() {
        DataParser parser = new JsonArrayParser();
        List<String> result = parser.parseData("[\"one\", \"two\", \"three\"]");
        assertEquals(List.of("one", "two", "three"), result);
    }

    @Test
    void shouldRejectNullInput() {
        DataParser parser = new CsvParser();
        assertThrows(IllegalArgumentException.class, () -> parser.parseData(null));
    }

    @Test
    void shouldRejectBlankInput() {
        DataParser parser = new CsvParser();
        assertThrows(IllegalArgumentException.class, () -> parser.parseData("   "));
    }
}
