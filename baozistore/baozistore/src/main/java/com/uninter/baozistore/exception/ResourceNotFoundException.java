package com.uninter.baozistore.exception;

/**
 * Lancada quando um recurso (Cliente, Produto ou Pedido) nao e
 * encontrado pelo id informado.
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }
}
