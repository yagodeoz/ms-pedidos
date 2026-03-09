package com.hacom.pedidos.infraestructura.config;

import com.hacom.pedidos.aplicacion.puerto.entrada.OrderQueryUseCase;
import com.hacom.pedidos.aplicacion.puerto.entrada.ProcessOrderUseCase;
import com.hacom.pedidos.aplicacion.servicio.OrderQueryService;
import com.hacom.pedidos.aplicacion.servicio.OrderService;
import com.hacom.pedidos.aplicacion.validador.CreateOrderValidator;
import com.hacom.pedidos.dominio.puerto.salida.OrderProcessorPort;
import com.hacom.pedidos.dominio.puerto.salida.OrderRepositoryPort;
import com.hacom.pedidos.dominio.puerto.salida.SmsSenderPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public CreateOrderValidator createOrderValidator() {
        return new CreateOrderValidator();
    }

    @Bean
    public ProcessOrderUseCase processOrderUseCase(
            OrderProcessorPort orderProcessor,
            OrderRepositoryPort repository,
            SmsSenderPort smsSender,
            CreateOrderValidator validator
    ) {
        return new OrderService(orderProcessor, repository, smsSender, validator);
    }

    @Bean
    public OrderQueryUseCase orderQueryUseCase(OrderRepositoryPort repository) {
        return new OrderQueryService(repository);
    }
}