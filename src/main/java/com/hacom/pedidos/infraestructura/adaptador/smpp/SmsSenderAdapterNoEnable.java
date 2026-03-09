package com.hacom.pedidos.infraestructura.adaptador.smpp;

import com.hacom.pedidos.dominio.puerto.salida.SmsSenderPort;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

@Component
@ConditionalOnProperty(name = "smpp.enabled", havingValue = "false", matchIfMissing = true)
public class SmsSenderAdapterNoEnable implements SmsSenderPort {

    private static final Logger log = LogManager.getLogger(SmsSenderAdapterNoEnable.class);

    @Override
    public Mono<Void> send(String phoneNumber, String message) {
        log.info("SMPP deshabilitado. No se enviará SMS a {}. Mensaje: {}", phoneNumber, message);
        return Mono.empty();
    }
}