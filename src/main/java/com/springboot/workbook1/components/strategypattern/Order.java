package com.springboot.workbook1.components.strategypattern;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Order {
    private Long orderId;
    private Customer customer;
    private String itemName;
    private int totalPrice;
}
