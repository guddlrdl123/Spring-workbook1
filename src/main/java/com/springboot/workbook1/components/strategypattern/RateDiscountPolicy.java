package com.springboot.workbook1.components.strategypattern;

import org.springframework.stereotype.Component;
// 전략 구현체 : 정률 할인
@Component
public class RateDiscountPolicy implements DiscountPolicy{

    private static final int DISCOUNT_RATE = 10; // 10%할인

    @Override
    public int calculateDiscount(Order order) {
        return order.getTotalPrice() * DISCOUNT_RATE / 100;
    }

    @Override
    public String getPolicyName() {
        return "rateDisCountPolicy";
    }
}
