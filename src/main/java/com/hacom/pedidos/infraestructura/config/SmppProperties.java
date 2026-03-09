package com.hacom.pedidos.infraestructura.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "smpp")
@Getter
@Setter
public class SmppProperties {

    private String host;
    private int port;
    private String systemId;
    private String password;
    private String sender;
    private String systemType = "";
    private String addressRange = "";
}
