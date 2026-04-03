package com.springboot.workbook1.components.strategypattern;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Customer{
    private Long id;
    private String name;
    private boolean isVip;
}
