package com.hacom.pedidos.infraestructura.adaptador.mongo.document;

import lombok.Getter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;
import java.util.List;

@Getter
@Document("orders")
public class OrderDocument {

    @Id
    private ObjectId id;
    @Indexed(unique = true)
    private String orderId;
    private String customerId;
    private String customerPhoneNumber;
    private String status;
    private List<String> items;
    private Instant ts;

    public OrderDocument() {}

    public OrderDocument(
            String orderId,
            String customerId,
            String customerPhoneNumber,
            String status,
            List<String> items,
            Instant ts
    ) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.customerPhoneNumber = customerPhoneNumber;
        this.status = status;
        this.items = items;
        this.ts = ts;
    }

}