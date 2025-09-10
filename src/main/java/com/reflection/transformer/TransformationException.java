package com.reflection.transformer;

/**
 * Exceção específica para erros de transformação
 */
public class TransformationException extends RuntimeException {
    
    public TransformationException(String message) {
        super(message);
    }
    
    public TransformationException(String message, Throwable cause) {
        super(message, cause);
    }
}