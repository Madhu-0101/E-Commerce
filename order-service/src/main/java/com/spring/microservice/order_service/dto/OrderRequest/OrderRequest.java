package com.spring.microservice.order_service.dto.OrderRequest;

import java.math.BigDecimal;

public record OrderRequest(Long orderId, String orderNumber, BigDecimal price, Integer quantity, String skuCode) {
}
