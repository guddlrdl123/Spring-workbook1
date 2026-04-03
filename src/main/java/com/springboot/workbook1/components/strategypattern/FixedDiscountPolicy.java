package com.springboot.workbook1.components.strategypattern;
import org.springframework.stereotype.Component;

// 정액 할인
@Component
public class FixedDiscountPolicy implements DiscountPolicy{

    private static final int DISCOUNT_AMOUNT = 1000;

    @Override
    public int calculateDiscount(Order order) {
        return order.getTotalPrice() >= 10000 ? DISCOUNT_AMOUNT : 0;
    }

    @Override
    public String getPolicyName() {
        return "fixedDisCountPolicy";
    }
}
