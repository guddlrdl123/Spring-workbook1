package com.springboot.workbook1.service;

import com.springboot.workbook1.components.properties.GreetingProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class GreetingService {
    private final GreetingProperties greetingProperties;

    public void greet(String name) {
        if (!greetingProperties.isEnabled()){
            System.out.println("서비스 비활성화");
        }
        if (greetingProperties.getMaxLength() < greetingProperties.getMessage().length()){
            System.out.println("최대 길이는 100자 입니다.");
        }

        log.info("이름 : {}, 메세지: {}", name, greetingProperties.getMessage());
    }
}
