package com.example.cicd_demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class CalculatorServiceTest {

    @Test
    void shouldReturnSumOfTwoNumbers() {

        // Arrange: Khởi tạo đối tượng
        CalculatorService calculator = new CalculatorService();

        // Act: Gọi chức năng cần kiểm tra
        int result = calculator.add(5, 3);

        // Assert: Kiểm tra kết quả
        assertEquals(8, result);
    }
}
