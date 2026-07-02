package com.rolliedev.o2task.repository;

import com.rolliedev.o2task.model.Product;
import com.rolliedev.o2task.model.ProductStatus;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Component
public class InMemoryProductRepository implements ProductRepository {

    private final Map<Long, Product> products = new LinkedHashMap<>();
    private long idGenerator = 1L;

    {
        save(Product.builder()
                .name("Mobilný paušál")
                .price(new BigDecimal("20.00"))
                .status(ProductStatus.ON)
                .build());
        save(Product.builder()
                .name("Extra dáta")
                .price(new BigDecimal("6.00"))
                .status(ProductStatus.ON)
                .build());
        save(Product.builder()
                .name("O2 TV")
                .price(new BigDecimal("8.00"))
                .status(ProductStatus.OFF)
                .build());
        save(Product.builder()
                .name("Internet na doma")
                .price(new BigDecimal("25.00"))
                .status(ProductStatus.ON)
                .build());
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(products.get(id));
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(products.values());
    }

    @Override
    public Product save(Product entity) {
        entity.setId(idGenerator);
        products.put(idGenerator, entity);
        idGenerator++;

        return entity;
    }

    @Override
    public Product update(Product entity) {
        products.put(entity.getId(), entity);
        return entity;
    }
}
