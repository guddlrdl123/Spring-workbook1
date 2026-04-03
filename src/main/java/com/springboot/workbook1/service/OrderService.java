package com.springboot.workbook1.service;

import com.springboot.workbook1.components.strategypattern.DiscountPolicy;
import com.springboot.workbook1.components.strategypattern.Order;
import com.springboot.workbook1.components.strategypattern.OrderResult;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {
    private final Map<String, DiscountPolicy> discountPolicies;

    public OrderResult placeOrder(Order order, String policyName){
        DiscountPolicy policy = discountPolicies.get(policyName);
        if (policy == null){
            throw new IllegalArgumentException("존재하지 않는 할인 정책 : "+ policyName);
        }

        int discount = policy.calculateDiscount(order);
        return new OrderResult(order, discount);
    }

    // 사용 가능한 전략 목록 반환
    public List<String> getAvailablePolicies(){
        return discountPolicies.values().stream().map(DiscountPolicy::getPolicyName).collect(Collectors.toList());
    }

}
