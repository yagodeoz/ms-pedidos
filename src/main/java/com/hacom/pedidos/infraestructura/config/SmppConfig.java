package com.hacom.pedidos.infraestructura.config;

import com.cloudhopper.smpp.SmppBindType;
import com.cloudhopper.smpp.SmppSession;
import com.cloudhopper.smpp.SmppSessionConfiguration;
import com.cloudhopper.smpp.impl.DefaultSmppClient;
import com.cloudhopper.smpp.impl.DefaultSmppSessionHandler;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(SmppProperties.class)
@ConditionalOnProperty(name = "smpp.enabled", havingValue = "true")
public class SmppConfig {

    private static final Logger log = LogManager.getLogger(SmppConfig.class);

    private final SmppProperties smppProperties;

    public SmppConfig(SmppProperties smppProperties) {
        this.smppProperties = smppProperties;
    }

    @Bean(destroyMethod = "close")
    public SmppSession smppSession() throws Exception {
        DefaultSmppClient client = new DefaultSmppClient();

        SmppSessionConfiguration config = new SmppSessionConfiguration();
        config.setName("smpp-session");
        config.setHost(smppProperties.getHost());
        config.setPort(smppProperties.getPort());
        config.setSystemId(smppProperties.getSystemId());
        config.setPassword(smppProperties.getPassword());
        config.setSystemType(smppProperties.getSystemType());
        config.setType(SmppBindType.TRANSCEIVER);
        config.setInterfaceVersion((byte) 0x34);
        config.setConnectTimeout(10000);

        SmppSession session = client.bind(config, new DefaultSmppSessionHandler());

        log.info("Conexión SMPP exitosa. host={}, port={}, systemId={}",
                smppProperties.getHost(),
                smppProperties.getPort(),
                smppProperties.getSystemId());

        return session;
    }
}