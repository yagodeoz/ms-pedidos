package com.hacom.pedidos.dominio.puerto.salida;

import com.hacom.pedidos.dominio.modelo.Order;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.OffsetDateTime;

public interface OrderRepositoryPort {
    Mono<Order> save(Order order);
    Mono<Order> findByOrderId(String orderId);
    Mono<Boolean> existsByOrderId(String orderId);
    Mono<Long> countByTsBetween(OffsetDateTime from, OffsetDateTime to);
}
