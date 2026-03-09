package com.hacom.pedidos.infraestructura.config;

import akka.actor.ActorRef;
import akka.actor.ActorSystem;
import akka.actor.Props;
import com.hacom.pedidos.infraestructura.adaptador.akka.actor.OrderActor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AkkaConfig {

    private static final Logger log = LogManager.getLogger(AkkaConfig.class);

    @Bean(destroyMethod = "terminate")
    public ActorSystem actorSystem() {
        ActorSystem system = ActorSystem.create("ms-pedidos-system");
        log.info("ActorSystem de Akka inicializado: {}", system.name());
        return system;
    }

    @Bean
    public ActorRef orderActor(ActorSystem actorSystem) {
        ActorRef actorRef = actorSystem.actorOf(
                Props.create(OrderActor.class),
                "order-actor"
        );
        log.info("Actor de pedidos inicializado: {}", actorRef.path());
        return actorRef;
    }
}