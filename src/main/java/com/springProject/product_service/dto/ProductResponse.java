package com.springProject.product_service.dto;



import java.math.BigDecimal;


public record ProductResponse(String productId,String name, String description, BigDecimal price) {

}
