package com.kshrd.age_demo.dto;

import com.kshrd.age_demo.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequest {
    private String orderNumber;
    private BigDecimal totalAmount;
    private OrderStatus Orderstatus;
}
