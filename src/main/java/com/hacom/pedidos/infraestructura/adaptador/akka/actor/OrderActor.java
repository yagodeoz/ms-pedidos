package com.hacom.pedidos.infraestructura.adaptador.akka.actor;

import akka.actor.AbstractActor;
import com.hacom.pedidos.dominio.modelo.Order;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class OrderActor extends AbstractActor {

    private static final Logger log = LogManager.getLogger(OrderActor.class);

    @Override
    public Receive createReceive() {
        return receiveBuilder()
                .match(Order.class, this::procesarPedido)
                .build();
    }

    private void procesarPedido(Order order) {
        log.info(
                "Actor procesando pedido. orderId={}, customerId={}",
                order.orderId(),
                order.customerId()
        );
    }
}