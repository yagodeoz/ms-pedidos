package com.hacom.pedidos.infraestructura.adaptador.mongo.mapper;

import com.hacom.pedidos.dominio.modelo.Order;
import com.hacom.pedidos.dominio.modelo.OrderStatus;
import com.hacom.pedidos.infraestructura.adaptador.mongo.document.OrderDocument;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;

public final class OrderDocumentMapper {

    private OrderDocumentMapper() {}

    public static OrderDocument toDocument(Order order) {

        return new OrderDocument(
                order.orderId(),
                order.customerId(),
                order.customerPhoneNumber(),
                order.status().name(),
                order.items(),
                order.ts().toInstant()
        );
    }

    public static Order toDomain(OrderDocument doc) {

        return Order.restore(
                doc.getOrderId(),
                doc.getCustomerId(),
                doc.getCustomerPhoneNumber(),
                doc.getItems(),
                OrderStatus.valueOf(doc.getStatus()),
                OffsetDateTime.ofInstant(doc.getTs(), ZoneOffset.UTC)
        );
    }
}