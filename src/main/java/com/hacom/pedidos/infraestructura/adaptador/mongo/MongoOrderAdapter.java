package com.hacom.pedidos.infraestructura.adaptador.mongo;

import com.hacom.pedidos.dominio.modelo.Order;
import com.hacom.pedidos.dominio.puerto.salida.OrderRepositoryPort;

import com.hacom.pedidos.infraestructura.adaptador.mongo.document.OrderDocument;
import com.hacom.pedidos.infraestructura.adaptador.mongo.mapper.OrderDocumentMapper;

import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Component;

import reactor.core.publisher.Mono;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


import java.time.OffsetDateTime;

@Component
public class MongoOrderAdapter implements OrderRepositoryPort {

    private static final Logger log = LogManager.getLogger(MongoOrderAdapter.class);
    private final ReactiveMongoTemplate mongoTemplate;

    public MongoOrderAdapter(ReactiveMongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @Override
    public Mono<Order> save(Order order) {
        OrderDocument document = OrderDocumentMapper.toDocument(order);
        return mongoTemplate
                .save(document)
                .doOnSuccess(saved ->
                        log.info(
                                "Pedido guardado correctamente en MongoDB. orderId={}, estado={}",
                                order.orderId(),
                                order.status()
                        )
                )
                .doOnError(error ->
                        log.error(
                                "Error al guardar pedido en MongoDB. orderId={}",
                                order.orderId(),
                                error
                        )
                )
                .thenReturn(order);
    }

    @Override
    public Mono<Order> findByOrderId(String orderId) {
        log.info("Consultando pedido por orderId={}", orderId);
        Query query = Query.query(Criteria.where("orderId").is(orderId));

        return mongoTemplate
                .findOne(query, OrderDocument.class)
                .map(OrderDocumentMapper::toDomain)
                .doOnError(e ->
                        log.error("Error consultando pedido {}", orderId, e)
                );
    }

    @Override
    public Mono<Long> countByTsBetween(OffsetDateTime from, OffsetDateTime to) {
        log.info("Contando pedidos entre {} y {}", from, to);
        Query query = Query.query(
                Criteria.where("ts")
                        .gte(from.toInstant())
                        .lte(to.toInstant())
        );

        return mongoTemplate
                .count(query, OrderDocument.class)
                .doOnError(e ->
                        log.error("Error contando pedidos por rango de fechas", e)
                );
    }

    @Override
    public Mono<Boolean> existsByOrderId(String orderId) {
        Query query = new Query(
                Criteria.where("orderId").is(orderId)
        );
        return mongoTemplate.exists(query, OrderDocument.class);
    }
}