package com.hacom.pedidos.aplicacion.servicio;

import com.hacom.pedidos.aplicacion.dto.OrderResult;
import com.hacom.pedidos.aplicacion.puerto.entrada.CreateOrderCommand;
import com.hacom.pedidos.aplicacion.puerto.entrada.ProcessOrderUseCase;
import com.hacom.pedidos.aplicacion.validador.CreateOrderValidator;
import com.hacom.pedidos.dominio.modelo.Order;
import com.hacom.pedidos.dominio.modelo.OrderStatus;
import com.hacom.pedidos.dominio.puerto.salida.OrderProcessorPort;
import com.hacom.pedidos.dominio.puerto.salida.OrderRepositoryPort;
import com.hacom.pedidos.dominio.puerto.salida.SmsSenderPort;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import reactor.core.publisher.Mono;

public class OrderService implements ProcessOrderUseCase {

    private static final Logger log = LogManager.getLogger(OrderService.class);

    private final OrderProcessorPort orderProcessor;
    private final OrderRepositoryPort repository;
    private final SmsSenderPort smsSender;
    private final CreateOrderValidator validator;

    public OrderService(
            OrderProcessorPort orderProcessor,
            OrderRepositoryPort repository,
            SmsSenderPort smsSender,
            CreateOrderValidator validator
    ) {
        this.orderProcessor = orderProcessor;
        this.repository = repository;
        this.smsSender = smsSender;
        this.validator = validator;
    }

    @Override
    public Mono<OrderResult> processOrder(CreateOrderCommand command) {

        return Mono.fromCallable(() -> {
                    validator.validate(command);
                    return command;
                })
                .flatMap(cmd ->
                        repository.existsByOrderId(cmd.orderId())
                                .flatMap(exists -> {

                                    if (exists) {
                                        return Mono.error(
                                                new IllegalArgumentException(
                                                        "El pedido con id " + cmd.orderId() + " ya existe"
                                                )
                                        );
                                    }
                                    return Mono.just(cmd);
                                })
                )
                .doOnNext(cmd ->
                        log.info("Pedido recibido. orderId={}, customerId={}",
                                cmd.orderId(),
                                cmd.customerId())
                )
                .map(cmd -> Order.create(
                        cmd.orderId(),
                        cmd.customerId(),
                        cmd.customerPhoneNumber(),
                        cmd.items()
                ))
                .flatMap(orderProcessor::process)
                .flatMap(repository::save)
                .flatMap(saved ->
                        smsSender.send(
                                saved.customerPhoneNumber(),
                                "El pedido " + saved.orderId() + " ha sido procesado"
                        ).thenReturn(saved)
                )
                .map(saved ->
                        new OrderResult(saved.orderId(), OrderStatus.PROCESSED)
                )
                .doOnSuccess(result ->
                        log.info("Pedido {} procesado correctamente", result.orderId())
                )
                .doOnError(error ->
                        log.error("Error procesando pedido {}", command.orderId(), error)
                );
    }
}