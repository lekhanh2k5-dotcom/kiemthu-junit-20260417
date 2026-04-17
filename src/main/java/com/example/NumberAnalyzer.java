package com.example;

import java.util.LinkedHashMap;
import java.util.Map;

public class NumberAnalyzer {

    public String classifyNumber(int number) {
        if (number < 0) {
            return "NEGATIVE";
        } else if (number == 0) {
            return "ZERO";
        } else if (number % 2 == 0) {
            return "POSITIVE_EVEN";
        } else {
            return "POSITIVE_ODD";
        }
    }

    public Map<String, Integer> analyzeRange(int start, int end) {
        Map<String, Integer> counts = new LinkedHashMap<>();
        counts.put("NEGATIVE", 0);
        counts.put("ZERO", 0);
        counts.put("POSITIVE_EVEN", 0);
        counts.put("POSITIVE_ODD", 0);

        for (int value = start; value <= end; value++) {
            String type = classifyNumber(value);
            counts.put(type, counts.get(type) + 1);
        }

        return counts;
    }
}