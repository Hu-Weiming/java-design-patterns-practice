package com.huweiming.patterns.templatemethod;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CsvParser extends DataParser {

    @Override
    protected List<String> tokenize(String data) {
        return Arrays.asList(data.split(","));
    }

    @Override
    protected List<String> process(List<String> tokens) {
        return tokens.stream()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }
}
