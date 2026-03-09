package com.hacom.pedidos.aplicacion.puerto.entrada;

import java.util.List;

public record CreateOrderCommand(
        String orderId,
        String customerId,
        String customerPhoneNumber,
        List<String> items
) {}
