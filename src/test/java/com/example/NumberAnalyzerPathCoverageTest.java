package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Map;
import org.junit.jupiter.api.Test;

class NumberAnalyzerPathCoverageTest {

    private final NumberAnalyzer analyzer = new NumberAnalyzer();

    @Test
    void analyzeRange_zeroIterationPath_whenStartGreaterThanEnd() {
        Map<String, Integer> counts = analyzer.analyzeRange(3, 2);

        assertEquals(0, counts.get("NEGATIVE"));
        assertEquals(0, counts.get("ZERO"));
        assertEquals(0, counts.get("POSITIVE_EVEN"));
        assertEquals(0, counts.get("POSITIVE_ODD"));
    }

    @Test
    void analyzeRange_singleIterationPath_negative() {
        Map<String, Integer> counts = analyzer.analyzeRange(-1, -1);

        assertEquals(1, counts.get("NEGATIVE"));
        assertEquals(0, counts.get("ZERO"));
        assertEquals(0, counts.get("POSITIVE_EVEN"));
        assertEquals(0, counts.get("POSITIVE_ODD"));
    }

    @Test
    void analyzeRange_singleIterationPath_zero() {
        Map<String, Integer> counts = analyzer.analyzeRange(0, 0);

        assertEquals(0, counts.get("NEGATIVE"));
        assertEquals(1, counts.get("ZERO"));
        assertEquals(0, counts.get("POSITIVE_EVEN"));
        assertEquals(0, counts.get("POSITIVE_ODD"));
    }

    @Test
    void analyzeRange_singleIterationPath_positiveEven() {
        Map<String, Integer> counts = analyzer.analyzeRange(2, 2);

        assertEquals(0, counts.get("NEGATIVE"));
        assertEquals(0, counts.get("ZERO"));
        assertEquals(1, counts.get("POSITIVE_EVEN"));
        assertEquals(0, counts.get("POSITIVE_ODD"));
    }

    @Test
    void analyzeRange_singleIterationPath_positiveOdd() {
        Map<String, Integer> counts = analyzer.analyzeRange(3, 3);

        assertEquals(0, counts.get("NEGATIVE"));
        assertEquals(0, counts.get("ZERO"));
        assertEquals(0, counts.get("POSITIVE_EVEN"));
        assertEquals(1, counts.get("POSITIVE_ODD"));
    }
}