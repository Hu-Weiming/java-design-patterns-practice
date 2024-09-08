package com.huweiming.patterns.templatemethod;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class JsonArrayParser extends DataParser {

    @Override
    protected List<String> tokenize(String data) {
        String content = data.replaceAll("[\\[\\]\"]", "");
        return Arrays.asList(content.split(","));
    }

    @Override
    protected List<String> process(List<String> tokens) {
        return tokens.stream()
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toList());
    }

    @Override
    protected void logResult(List<String> result) {
        System.out.println("JSON array parsed: " + result.size() + " elements");
    }
}
