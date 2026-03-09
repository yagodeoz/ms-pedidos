package com.hacom.pedidos.aplicacion.validador;

import com.hacom.pedidos.aplicacion.puerto.entrada.CreateOrderCommand;

public class CreateOrderValidator {

    public void validate(CreateOrderCommand command) {
        if (command == null) {
            throw new IllegalArgumentException("El comando no puede ser nulo");
        }
        if (command.orderId() == null || command.orderId().isBlank()) {
            throw new IllegalArgumentException("El orderId es obligatorio");
        }
        if (command.customerId() == null || command.customerId().isBlank()) {
            throw new IllegalArgumentException("El customerId es obligatorio");
        }
        if (command.customerPhoneNumber() == null || command.customerPhoneNumber().isBlank()) {
            throw new IllegalArgumentException("El número de teléfono es obligatorio");
        }
        if (command.items() == null || command.items().isEmpty()) {
            throw new IllegalArgumentException("La lista de ítems no puede estar vacía");
        }
    }
}