package com.rolliedev.o2task.http.rest;

import com.rolliedev.o2task.dto.ProductDto;
import com.rolliedev.o2task.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductRestController {

    private final ProductService productService;

    @GetMapping
    public List<ProductDto> findAll() {
        return productService.getAllProducts();
    }

    @PatchMapping("/{id}/disable")
    public ProductDto disableProduct(@PathVariable Long id) {
        return productService.disableProduct(id);
    }
}
