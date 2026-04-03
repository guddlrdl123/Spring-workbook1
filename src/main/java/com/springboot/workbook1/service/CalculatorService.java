package com.springboot.workbook1.service;

import com.springboot.workbook1.components.calculator.AddCalculator;
import com.springboot.workbook1.components.calculator.MultiplyCalculator;
import com.springboot.workbook1.service.calculator.Calculator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CalculatorService {

    private final AddCalculator addCalculator;
    private final MultiplyCalculator multiplyCalculator;

    public long add() {
        return addCalculator.calculate(10, 5);
    }

    public long multi(){
        return multiplyCalculator.calculate(10,5);
    }

}
