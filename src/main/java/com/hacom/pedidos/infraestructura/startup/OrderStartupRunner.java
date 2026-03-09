package com.hacom.pedidos.infraestructura.startup;

import com.hacom.pedidos.aplicacion.dto.OrderResult;
import com.hacom.pedidos.aplicacion.puerto.entrada.CreateOrderCommand;
import com.hacom.pedidos.aplicacion.puerto.entrada.ProcessOrderUseCase;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class OrderStartupRunner implements CommandLineRunner {

    private static final Logger log = LogManager.getLogger(OrderStartupRunner.class);

    private final ProcessOrderUseCase processOrderUseCase;

    public OrderStartupRunner(ProcessOrderUseCase processOrderUseCase) {
        this.processOrderUseCase = processOrderUseCase;
    }

    @Override
    public void run(String... args) {

        log.info("Creando pedido de prueba al iniciar la aplicación");

        CreateOrderCommand command = new CreateOrderCommand(
                "PEDIDO-1",
                "CLIENTE-001",
                "593999999999",
                List.of("SIM_CARD", "PLAN_PREPAGO")
        );

        try {
            OrderResult result = processOrderUseCase
                    .processOrder(command)
                    .block();

            log.info("Pedido creado correctamente. orderId={}, estado={}",
                    result.orderId(),
                    result.status());

        } catch (Exception error) {
            log.error("Error creando pedido de prueba", error);
        }
    }
}