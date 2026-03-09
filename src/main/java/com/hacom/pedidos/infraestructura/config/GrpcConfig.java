package com.hacom.pedidos.infraestructura.config;

import com.hacom.pedidos.infraestructura.grpc.OrderGrpcController;
import io.grpc.Server;
import io.grpc.ServerBuilder;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GrpcConfig {

    private static final Logger log = LogManager.getLogger(GrpcConfig.class);

    @Value("${grpcPort}")
    private int grpcPort;

    @Bean(initMethod = "start", destroyMethod = "shutdown")
    public Server grpcServer(OrderGrpcController orderGrpcController) throws Exception {
        Server server = ServerBuilder
                .forPort(grpcPort)
                .addService(orderGrpcController)
                .build();
        log.info("Servidor gRPC configurado en el puerto {}", grpcPort);
        return server;
    }
}