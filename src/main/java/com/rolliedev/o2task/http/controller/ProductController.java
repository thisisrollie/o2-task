package com.rolliedev.o2task.http.controller;

import com.rolliedev.o2task.dto.ProductDto;
import com.rolliedev.o2task.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public String findAll(Model model) {
        List<ProductDto> products = productService.getAllProducts();
        model.addAttribute("products", products);

        return "product/products";
    }

    @PostMapping("/{id}/disable")
    public String disableProduct(@PathVariable Long id) {
        productService.disableProduct(id);

        return "redirect:/products";
    }
}
