package com.springboot.workbook1.components.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@ConfigurationProperties(prefix = "app.greeting")
@Component
@Data
public class GreetingProperties {
    private String message;
    private int maxLength;
    private boolean enabled;

}
