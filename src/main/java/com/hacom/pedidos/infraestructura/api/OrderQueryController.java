package com.hacom.pedidos.infraestructura.api;

import com.hacom.pedidos.aplicacion.dto.OrderCountResponse;
import com.hacom.pedidos.aplicacion.dto.OrderStatusResponse;
import com.hacom.pedidos.aplicacion.puerto.entrada.OrderQueryUseCase;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.time.OffsetDateTime;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderQueryController {

    private static final Logger log = LogManager.getLogger(OrderQueryController.class);

    private final OrderQueryUseCase orderQueryUseCase;

    public OrderQueryController(OrderQueryUseCase orderQueryUseCase) {
        this.orderQueryUseCase = orderQueryUseCase;
    }

    @GetMapping("/{orderId}/status")
    public Mono<OrderStatusResponse> getOrderStatus(@PathVariable String orderId) {

        log.info("Consultar el estado del pedido {}", orderId);

        return orderQueryUseCase.getOrderStatus(orderId)
                .doOnError(error ->
                        log.error("Error al consultar el estado del pedido {}", orderId, error)
                );
    }

    @GetMapping("/count")
    public Mono<OrderCountResponse> countOrdersByDateRange(
            @RequestParam("from")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            OffsetDateTime from,
            @RequestParam("to")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            OffsetDateTime to) {

        log.info("Contar pedidos desde {} hasta {}", from, to);

        return orderQueryUseCase.countOrdersByDateRange(from, to)
                .doOnError(error ->
                        log.error("Error al consultar el total de pedidos por rango de fechas", error)
                );
    }
}