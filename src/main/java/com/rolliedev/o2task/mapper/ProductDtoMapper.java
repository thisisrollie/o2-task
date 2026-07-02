package com.rolliedev.o2task.mapper;

import com.rolliedev.o2task.dto.ProductDto;
import com.rolliedev.o2task.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductDtoMapper implements Mapper<Product, ProductDto> {

    @Override
    public ProductDto map(Product from) {
        return new ProductDto(
                from.getId(),
                from.getName(),
                from.getPrice(),
                from.getStatus()
        );
    }
}
