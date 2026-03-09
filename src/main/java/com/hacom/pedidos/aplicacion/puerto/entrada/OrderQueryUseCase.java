package com.hacom.pedidos.aplicacion.puerto.entrada;

import com.hacom.pedidos.aplicacion.dto.OrderCountResponse;
import com.hacom.pedidos.aplicacion.dto.OrderStatusResponse;
import reactor.core.publisher.Mono;

import java.time.OffsetDateTime;

public interface OrderQueryUseCase {

    Mono<OrderStatusResponse> getOrderStatus(String orderId);
    Mono<OrderCountResponse> countOrdersByDateRange(
            OffsetDateTime from,
            OffsetDateTime to
    );
}