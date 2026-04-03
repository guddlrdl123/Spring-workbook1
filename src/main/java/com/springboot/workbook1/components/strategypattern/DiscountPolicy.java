package com.springboot.workbook1.components.strategypattern;

// 할인 전략
// 1. 정률 할인 - 퍼센트 할인
// 2. 정액 학인 - 금액 할인
// 3. VIP 할인 - 이점을 준 할인
public interface DiscountPolicy {
    int calculateDiscount(Order order);
    String getPolicyName();
}



