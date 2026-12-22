package com.example.cicd_demo;

public class CalculatorService {

    public int add(int a, int b) {
        return a + b;
    }
     public int divide(int a, int b) {
       if (b == 0) {
            throw new IllegalArgumentException("Khong the chia cho 0");
        }
        return a / b;
    }
}
