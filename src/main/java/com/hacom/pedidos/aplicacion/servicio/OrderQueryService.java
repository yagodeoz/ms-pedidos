package com.hacom.pedidos.aplicacion.servicio;

import com.hacom.pedidos.aplicacion.dto.OrderCountResponse;
import com.hacom.pedidos.aplicacion.dto.OrderStatusResponse;
import com.hacom.pedidos.aplicacion.puerto.entrada.OrderQueryUseCase;
import com.hacom.pedidos.dominio.puerto.salida.OrderRepositoryPort;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import reactor.core.publisher.Mono;

import java.time.OffsetDateTime;

public class OrderQueryService implements OrderQueryUseCase {

    private static final Logger log = LogManager.getLogger(OrderQueryService.class);

    private final OrderRepositoryPort orderRepositoryPort;

    public OrderQueryService(OrderRepositoryPort orderRepositoryPort) {
        this.orderRepositoryPort = orderRepositoryPort;
    }

    @Override
    public Mono<OrderStatusResponse> getOrderStatus(String orderId) {

        log.info("Consultando estado del pedido {}", orderId);

        return orderRepositoryPort.findByOrderId(orderId)
                .map(order -> new OrderStatusResponse(
                        order.orderId(),
                        order.status().name()
                ));
    }

    @Override
    public Mono<OrderCountResponse> countOrdersByDateRange(OffsetDateTime from, OffsetDateTime to) {

        log.info("Consultando total de pedidos desde {} hasta {}", from, to);

        return orderRepositoryPort.countByTsBetween(from, to)
                .map(OrderCountResponse::new);
    }
}
