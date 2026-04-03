package com.springboot.workbook1.components.calculator;

import com.springboot.workbook1.service.calculator.Calculator;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class AddCalculator implements Calculator{

    @Override
    public long calculate(int a, int b) {
        return a+b;
    }
}
