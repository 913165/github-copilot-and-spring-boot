package com.cityshop;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {
    @Mock
    private ProductRepository productRepository;

    @Mock
    private OrderMail orderMail;

    @InjectMocks
    private OrderService orderService;

    @Test
    void lowersStockAndSendsMail() {
        Product product = new Product("Lamp", 500, 5);
        when(productRepository.findById(1))
                .thenReturn(Optional.of(product));

        orderService.order(1, 2, "buyer@example.com");

        assertThat(product.getStock()).isEqualTo(3);
        verify(productRepository).save(product);
        verify(orderMail).send("buyer@example.com", "2 x Lamp");
    }

    @Test
    void unknownProductSendsNoMail() {
        when(productRepository.findById(1)).thenReturn(Optional.empty());

        assertThatThrownBy(() ->
                orderService.order(1, 2, "buyer@example.com"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Product not found: 1");

        verifyNoInteractions(orderMail);
    }

    @Test
    void insufficientStockDoesNotSaveOrSendMail() {
        Product product = new Product("Lamp", 500, 1);
        when(productRepository.findById(1))
                .thenReturn(Optional.of(product));

        assertThatThrownBy(() ->
                orderService.order(1, 2, "buyer@example.com"))
                .isInstanceOf(IllegalStateException.class);

        verify(productRepository, never()).save(any(Product.class));
        verifyNoInteractions(orderMail);
    }
}
