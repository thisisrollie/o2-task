package com.rolliedev.o2task.dto;

import com.rolliedev.o2task.model.ProductStatus;

import java.math.BigDecimal;

public record ProductDto(Long id,
                         String name,
                         BigDecimal price,
                         ProductStatus status) {
}
