package com.rolliedev.o2task;

import com.rolliedev.o2task.dto.ProductDto;
import com.rolliedev.o2task.exception.ProductNotFoundException;
import com.rolliedev.o2task.mapper.ProductDtoMapper;
import com.rolliedev.o2task.model.Product;
import com.rolliedev.o2task.model.ProductStatus;
import com.rolliedev.o2task.repository.ProductRepository;
import com.rolliedev.o2task.service.ProductService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doReturn;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock
    private ProductRepository productRepository;
    @Mock
    private ProductDtoMapper productDtoMapper;
    @InjectMocks
    private ProductService productService;

    @Test
    public void shouldFindAllProducts() {
        Product product1 = createProduct(1L, "Mobilný paušál", new BigDecimal("20.00"), ProductStatus.ON);
        Product product2 = createProduct(2L, "Extra dáta", new BigDecimal("6.00"), ProductStatus.OFF);
        ProductDto dto1 = createProductDto(1L, "Mobilný paušál", new BigDecimal("20.00"), ProductStatus.ON);
        ProductDto dto2 = createProductDto(2L, "Extra dáta", new BigDecimal("6.00"), ProductStatus.OFF);

        doReturn(List.of(product1, product2))
                .when(productRepository).findAll();
        doReturn(dto1).when(productDtoMapper).map(product1);
        doReturn(dto2).when(productDtoMapper).map(product2);

        List<ProductDto> actualResult = productService.getAllProducts();

        assertThat(actualResult).containsExactlyInAnyOrder(dto1, dto2);

        verify(productRepository).findAll();
        verify(productDtoMapper).map(product1);
        verify(productDtoMapper).map(product2);
    }

    @Test
    void shouldDisableProductIfProductIsOn() {
        Product product = createProduct(1L, "Mobilný paušál", new BigDecimal("20.00"), ProductStatus.ON);
        ProductDto dto = createProductDto(1L, "Mobilný paušál", new BigDecimal("20.00"), ProductStatus.OFF);

        doReturn(Optional.of(product)).when(productRepository).findById(1L);
        doReturn(product).when(productRepository).update(product);
        doReturn(dto).when(productDtoMapper).map(product);

        ProductDto actualResult = productService.disableProduct(1L);

        assertThat(product.getStatus()).isEqualTo(ProductStatus.OFF);
        assertThat(actualResult).isEqualTo(dto);

        verify(productRepository).findById(1L);
        verify(productRepository).update(product);
        verify(productDtoMapper).map(product);
    }

    @Test
    void shouldNotUpdateProductIfProductIsOff() {
        Product product = createProduct(2L, "Extra dáta", new BigDecimal("6.00"), ProductStatus.OFF);
        ProductDto dto = createProductDto(2L, "Extra dáta", new BigDecimal("6.00"), ProductStatus.OFF);

        doReturn(Optional.of(product)).when(productRepository).findById(2L);
        doReturn(dto).when(productDtoMapper).map(product);

        ProductDto actualResult = productService.disableProduct(2L);

        assertThat(actualResult).isEqualTo(dto);

        verify(productRepository).findById(2L);
        verify(productDtoMapper).map(product);
        verify(productRepository, never()).update(product);
    }

    @Test
    void shouldThrowExceptionIfProductNotFound() {
        doReturn(Optional.empty()).when(productRepository).findById(99L);

        assertThatThrownBy(() -> productService.disableProduct(99L))
                .isInstanceOf(ProductNotFoundException.class);

        verify(productRepository).findById(99L);
        verify(productRepository, never()).update(any());
        verifyNoInteractions(productDtoMapper);
    }

    private Product createProduct(Long id, String name, BigDecimal price, ProductStatus status) {
        return Product.builder()
                .id(id)
                .name(name)
                .price(price)
                .status(status)
                .build();
    }

    private ProductDto createProductDto(Long id, String name, BigDecimal price, ProductStatus status) {
        return new ProductDto(id, name, price, status);
    }
}