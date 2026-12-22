package com.example.cicd_demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class CalculatorServiceTest {

    @Test
    void shouldReturnSumOfTwoNumbers() {
        CalculatorService calculator = new CalculatorService();
        int result = calculator.add(5, 3);
        assertEquals(8, result);
    }

    @Test
    void shouldReturnQuotientOfTwoNumbers() {
        CalculatorService calculator = new CalculatorService();
        int result = calculator.divide(10, 2);
        assertEquals(5, result);
    }
}
