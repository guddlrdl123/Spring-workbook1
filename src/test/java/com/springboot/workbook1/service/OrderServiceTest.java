package com.springboot.workbook1.service;

import com.springboot.workbook1.components.strategypattern.Customer;
import com.springboot.workbook1.components.strategypattern.Order;
import com.springboot.workbook1.components.strategypattern.OrderResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class OrderServiceTest {
    @Autowired
    OrderService orderService;

    // 사용 가능한 전략 목록 불러오기
    @Test
    @DisplayName("OrderService의 사용 가능한 할인 전략 목록")
    public void getOrderServiceStrategy() {
        System.out.println(
                orderService.getAvailablePolicies()
        );
    }

    @Test
    @DisplayName("OrderService의 정률 할인 전략 사용")
    public void getRateOrderServiceStrategy(){
        Customer customer = new Customer(100L, "홍길동", true);
        Order testOrder = new Order(1L, customer, "컴퓨터", 3000000);
        OrderResult result= orderService.placeOrder(testOrder, "VIPDisCountPolicy");
        System.out.println(result);
    }
}
