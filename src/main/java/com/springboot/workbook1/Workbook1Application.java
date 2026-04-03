package com.springboot.workbook1;

import com.springboot.workbook1.components.calculator.AddCalculator;
import com.springboot.workbook1.service.CalculatorService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@RequiredArgsConstructor
public class Workbook1Application {
    private final CalculatorService calculatorService;


    public static void main(String[] args) {

        SpringApplication.run(Workbook1Application.class, args);
    }
    // CommandLineRunner : 애플리케이션 시작 후 자동으로 실행되는 코드 작성
    @Bean
    public CommandLineRunner run() {
        return args -> {
            System.out.println("CommandLineRunner 실행 결과 입니다.");
            long addResult = calculatorService.add();
            long multiResult = calculatorService.multi();
            System.out.println("덧셈 결과 : "+ addResult);
            System.out.println("곱셈 결과 : "+ multiResult);

        };
    }
}
