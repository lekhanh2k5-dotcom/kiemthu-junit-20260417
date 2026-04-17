package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Map;
import org.junit.jupiter.api.Test;

class NumberAnalyzerStatementCoverageTest {

    private final NumberAnalyzer analyzer = new NumberAnalyzer();

    @Test
    void classifyNumber_coversAllBranches() {
        assertEquals("NEGATIVE", analyzer.classifyNumber(-7));
        assertEquals("ZERO", analyzer.classifyNumber(0));
        assertEquals("POSITIVE_EVEN", analyzer.classifyNumber(8));
        assertEquals("POSITIVE_ODD", analyzer.classifyNumber(9));
    }

    @Test
    void analyzeRange_coversLoopStatements() {
        Map<String, Integer> counts = analyzer.analyzeRange(-1, 2);

        assertEquals(1, counts.get("NEGATIVE"));
        assertEquals(1, counts.get("ZERO"));
        assertEquals(1, counts.get("POSITIVE_EVEN"));
        assertEquals(1, counts.get("POSITIVE_ODD"));
    }
}