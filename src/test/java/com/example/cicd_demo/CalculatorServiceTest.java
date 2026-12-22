package com.example.cicd_demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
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

    @Test
    void shouldThrowExceptionWhenDividingByZero() {
        CalculatorService calculator = new CalculatorService();
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(10, 0));
    }
}
