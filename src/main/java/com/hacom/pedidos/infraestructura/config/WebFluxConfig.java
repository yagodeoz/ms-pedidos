package com.hacom.pedidos.infraestructura.config;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.embedded.netty.NettyReactiveWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Configuration;

@Configuration
public class WebFluxConfig implements WebServerFactoryCustomizer<NettyReactiveWebServerFactory> {

    private static final Logger log = LogManager.getLogger(WebFluxConfig.class);

    @Value("${apiPort}")
    private int apiPort;

    @Override
    public void customize(NettyReactiveWebServerFactory factory) {
        factory.setPort(apiPort);
        log.info("Puerto de WebFlux configurado programáticamente en {}", apiPort);
    }
}