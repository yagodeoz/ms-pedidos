package com.hacom.pedidos;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PedidosApplication {

    private static final Logger log = LogManager.getLogger(PedidosApplication.class);

    public static void main(String[] args) {
        log.info("**************Iniciando microservicio de procesamiento de pedidos************");
        SpringApplication.run(PedidosApplication.class, args);
        log.info("**************Microservicio de pedidos iniciado correctamente****************");
    }
}