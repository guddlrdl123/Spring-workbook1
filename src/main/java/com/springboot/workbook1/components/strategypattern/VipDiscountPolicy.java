package com.springboot.workbook1.components.strategypattern;

import org.springframework.stereotype.Component;
// VIP 할인
@Component
public class VipDiscountPolicy implements DiscountPolicy{
    @Override
    public int calculateDiscount(Order order) {
        if (order.getCustomer().isVip()){
            return order.getTotalPrice() * 20 / 100; // 20% 할인
        }
        return 0;
    }

    @Override
    public String getPolicyName() {
        return "VIPDisCountPolicy";
    }
}
