package com.hacom.pedidos.aplicacion.puerto.entrada;

import com.hacom.pedidos.aplicacion.dto.OrderResult;
import reactor.core.publisher.Mono;

public interface ProcessOrderUseCase {
    Mono<OrderResult> processOrder(CreateOrderCommand command);
}
