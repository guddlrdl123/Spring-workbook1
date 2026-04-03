package com.springboot.workbook1.components.strategypattern;

import lombok.Getter;

@Getter
public class OrderResult {
    private final Order order;
    private final int discountAmount;
    private final int finalPrice;

    public OrderResult(Order order, int discountAmount){
        this.order = order;
        this.discountAmount = discountAmount;
        this.finalPrice = order.getTotalPrice() - discountAmount;
    }

    @Override
    public String toString() {
        return String.format(
                "주문 상품: %s | 원가: %d원 | 할인액: %d원 | 최종가: %d원",
                order.getItemName(), order.getTotalPrice(), discountAmount, finalPrice
        );
    }
}
