package com.hacom.pedidos.aplicacion.dto;

import com.hacom.pedidos.dominio.modelo.OrderStatus;

public record OrderResult(String orderId, OrderStatus status ) {}
