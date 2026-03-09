package com.hacom.pedidos.infraestructura.grpc;

import com.hacom.pedidos.aplicacion.puerto.entrada.CreateOrderCommand;
import com.hacom.pedidos.aplicacion.puerto.entrada.ProcessOrderUseCase;
import com.hacom.pedidos.grpc.CreateOrderRequest;
import com.hacom.pedidos.grpc.CreateOrderResponse;
import com.hacom.pedidos.grpc.OrderGrpcServiceGrpc;
import io.grpc.Status;
import io.grpc.stub.StreamObserver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;

@Component
public class OrderGrpcController extends OrderGrpcServiceGrpc.OrderGrpcServiceImplBase {

    private static final Logger log = LogManager.getLogger(OrderGrpcController.class);

    private final ProcessOrderUseCase processOrderUseCase;

    public OrderGrpcController(ProcessOrderUseCase processOrderUseCase) {
        this.processOrderUseCase = processOrderUseCase;
    }

    @Override
    public void createOrder(CreateOrderRequest request,
                            StreamObserver<CreateOrderResponse> responseObserver) {

        log.info("Solicitud gRPC recibida para crear pedido. orderId={}, customerId={}",
                request.getOrderId(),
                request.getCustomerId());

        CreateOrderCommand command = new CreateOrderCommand(
                request.getOrderId(),
                request.getCustomerId(),
                request.getCustomerPhoneNumber(),
                request.getItemsList()
        );

        processOrderUseCase.processOrder(command)
                .map(result -> CreateOrderResponse.newBuilder()
                        .setOrderId(result.orderId())
                        .setStatus(result.status().name())
                        .build())
                .subscribe(
                        response -> {
                            log.info("Respuesta gRPC generada correctamente. orderId={}, status={}",
                                    response.getOrderId(),
                                    response.getStatus());

                            responseObserver.onNext(response);
                            responseObserver.onCompleted();
                        },
                        error -> {
                            log.error("Error procesando solicitud gRPC. orderId={}", request.getOrderId(), error);

                            if (error instanceof IllegalArgumentException) {
                                responseObserver.onError(
                                        Status.INVALID_ARGUMENT
                                                .withDescription(error.getMessage())
                                                .asRuntimeException()
                                );
                                return;
                            }

                            responseObserver.onError(
                                    Status.INTERNAL
                                            .withDescription("Error interno procesando el pedido")
                                            .asRuntimeException()
                            );
                        }
                );
    }
}