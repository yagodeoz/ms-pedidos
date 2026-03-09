package com.hacom.pedidos.dominio.puerto.salida;

import reactor.core.publisher.Mono;

public interface SmsSenderPort {
    Mono<Void> send(String phoneNumber, String message);
}
