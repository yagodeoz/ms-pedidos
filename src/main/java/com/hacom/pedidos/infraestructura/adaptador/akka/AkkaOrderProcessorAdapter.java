package com.hacom.pedidos.infraestructura.adaptador.akka;

import akka.actor.ActorRef;
import com.hacom.pedidos.dominio.modelo.Order;
import com.hacom.pedidos.dominio.modelo.OrderStatus;
import com.hacom.pedidos.dominio.puerto.salida.OrderProcessorPort;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
public class AkkaOrderProcessorAdapter implements OrderProcessorPort {

    private static final Logger log = LogManager.getLogger(AkkaOrderProcessorAdapter.class);

    private final ActorRef orderActor;

    public AkkaOrderProcessorAdapter(ActorRef orderActor) {
        this.orderActor = orderActor;
    }

    @Override
    public Mono<Order> process(Order order) {

        log.info(
                "Enviando pedido al actor para procesamiento. orderId={}, customerId={}",
                order.orderId(),
                order.customerId()
        );

        Order processingOrder = order.withStatus(OrderStatus.PROCESSING);

        log.info(
                "Pedido enviadose correctamente al actor. orderId={}, estado={}",
                processingOrder.orderId(),
                processingOrder.status()
        );

        orderActor.tell(order, ActorRef.noSender());
        processingOrder = order.withStatus(OrderStatus.PROCESSED);

        log.info(
                "Pedido procsado correctamente por actor. orderId={}, estado={}",
                processingOrder.orderId(),
                processingOrder.status()
        );

        return Mono.just(processingOrder);
    }
}