package com.hacom.pedidos.aplicacion.dto;

public record OrderStatusResponse(
        String orderId,
        String status
) {
}