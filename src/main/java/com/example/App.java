package com.example;

import java.util.Map;

public class App {
    public static void main(String[] args) {
        NumberAnalyzer analyzer = new NumberAnalyzer();
        Map<String, Integer> result = analyzer.analyzeRange(-3, 5);

        System.out.println("Thong ke tu -3 den 5:");
        for (Map.Entry<String, Integer> entry : result.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}