package com.rolliedev.o2task.service;

import com.rolliedev.o2task.dto.ProductDto;
import com.rolliedev.o2task.exception.ProductNotFoundException;
import com.rolliedev.o2task.mapper.ProductDtoMapper;
import com.rolliedev.o2task.model.Product;
import com.rolliedev.o2task.model.ProductStatus;
import com.rolliedev.o2task.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductDtoMapper productDtoMapper;

    public List<ProductDto> getAllProducts() {
        return productRepository.findAll().stream()
                .map(productDtoMapper::map)
                .toList();
    }

    public ProductDto disableProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        if (product.getStatus() == ProductStatus.OFF) {
            return productDtoMapper.map(product);
        }

        product.setStatus(ProductStatus.OFF);
        return productDtoMapper.map(productRepository.update(product));
    }
}
