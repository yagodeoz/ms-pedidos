package com.hacom.pedidos.infraestructura.adaptador.smpp;

import com.cloudhopper.smpp.SmppSession;
import com.cloudhopper.smpp.pdu.SubmitSm;
import com.cloudhopper.smpp.type.Address;
import com.hacom.pedidos.dominio.puerto.salida.SmsSenderPort;
import com.hacom.pedidos.infraestructura.config.SmppProperties;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

import java.nio.charset.StandardCharsets;

@Component
@ConditionalOnProperty(name = "smpp.enabled", havingValue = "true")
public class SmppSmsAdapter implements SmsSenderPort {

    private static final Logger log = LogManager.getLogger(SmppSmsAdapter.class);

    private final SmppSession smppSession;
    private final SmppProperties smppProperties;

    public SmppSmsAdapter(SmppSession smppSession, SmppProperties smppProperties) {
        this.smppSession = smppSession;
        this.smppProperties = smppProperties;
    }

    @Override
    public Mono<Void> send(String phoneNumber, String message) {
        return Mono.fromCallable(() -> {
                    SubmitSm submit = new SubmitSm();
                    submit.setSourceAddress(new Address((byte) 0x03, (byte) 0x00, smppProperties.getSender()));
                    submit.setDestAddress(new Address((byte) 0x01, (byte) 0x01, phoneNumber));
                    submit.setShortMessage(message.getBytes(StandardCharsets.UTF_8));

                    log.info("Enviando SMS a {} desde {}", phoneNumber, smppProperties.getSender());
                    smppSession.submit(submit, 10000);
                    log.info("SMS enviado exitosamente a {}", phoneNumber);
                    return true;
                })
                .subscribeOn(Schedulers.boundedElastic())
                .then();
    }
}