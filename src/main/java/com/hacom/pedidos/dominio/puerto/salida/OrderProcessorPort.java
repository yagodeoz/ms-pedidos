package com.hacom.pedidos.dominio.puerto.salida;

import com.hacom.pedidos.dominio.modelo.Order;
import reactor.core.publisher.Mono;

public interface OrderProcessorPort {
    Mono<Order> process(Order order);
}
