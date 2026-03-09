package com.hacom.pedidos.dominio.modelo;

import java.time.OffsetDateTime;
import java.util.List;

public record Order(
        String orderId,
        String customerId,
        String customerPhoneNumber,
        List<String> items,
        OrderStatus status,
        OffsetDateTime ts
) {
    public static Order create(
            String orderId,
            String customerId,
            String customerPhoneNumber,
            List<String> items
    ) {
        return new Order(
                orderId,
                customerId,
                customerPhoneNumber,
                items,
                OrderStatus.RECEIVED,
                OffsetDateTime.now()
        );
    }

    public Order withStatus(OrderStatus newStatus) {
        return new Order(
                orderId,
                customerId,
                customerPhoneNumber,
                items,
                newStatus,
                ts
        );
    }

    public static Order restore(
            String orderId,
            String customerId,
            String customerPhoneNumber,
            List<String> items,
            OrderStatus status,
            OffsetDateTime ts
    ) {
        return new Order(
                orderId,
                customerId,
                customerPhoneNumber,
                items,
                status,
                ts
        );
    }
}
