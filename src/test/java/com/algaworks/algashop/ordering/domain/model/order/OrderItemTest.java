package com.algaworks.algashop.ordering.domain.model.order;

import com.algaworks.algashop.ordering.domain.model.product.ProductTestDataBuilder;
import com.algaworks.algashop.ordering.domain.model.product.Product;
import com.algaworks.algashop.ordering.domain.model.commons.Quantity;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class OrderItemTest {

    @Test
    void shouldGenerateBrandNewOrderItem() {
        Product product = ProductTestDataBuilder.aProduct().build();
        Quantity quantity = new Quantity(1);
        OrderId orderId = new OrderId();
        OrderItem orderItem = OrderItem.brandNew()
                .orderId(orderId)
                .product(product)
                .quantity(quantity)
                .build();

        Assertions.assertWith(orderItem,
                oi -> Assertions.assertThat(oi.id()).isNotNull(),
                oi -> Assertions.assertThat(oi.orderId()).isEqualTo(orderId),
                oi -> Assertions.assertThat(oi.productId()).isEqualTo(product.id()),
                oi -> Assertions.assertThat(oi.productName()).isEqualTo(product.name()),
                oi -> Assertions.assertThat(oi.price()).isEqualTo(product.price()),
                oi -> Assertions.assertThat(oi.quantity()).isEqualTo(quantity),
                oi -> Assertions.assertThat(oi.totalAmount()).isEqualTo(product.price().multiply(quantity))
        );
    }

}