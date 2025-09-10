package com.reflection.serializer;

/**
 * Exceção específica para erros de serialização JSON
 */
public class JsonSerializationException extends RuntimeException {
    
    public JsonSerializationException(String message) {
        super(message);
    }
    
    public JsonSerializationException(String message, Throwable cause) {
        super(message, cause);
    }
}