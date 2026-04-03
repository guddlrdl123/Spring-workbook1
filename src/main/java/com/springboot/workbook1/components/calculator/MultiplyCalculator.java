package com.springboot.workbook1.components.calculator;

import com.springboot.workbook1.service.calculator.Calculator;
import org.springframework.stereotype.Component;

@Component
public class MultiplyCalculator implements Calculator {
    @Override
    public long calculate(int a, int b) {
        return a*b;
    }
}
