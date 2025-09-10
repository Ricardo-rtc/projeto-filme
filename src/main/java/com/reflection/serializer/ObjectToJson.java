package com.reflection.serializer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/**
 * Serializador que converte objetos em JSON usando Reflection
 */
public class ObjectToJson {
    
    private final ObjectMapper objectMapper;
    
    public ObjectToJson() {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    /**
     * Converte um objeto para JSON string
     * 
     * @param o objeto a ser serializado
     * @return string JSON indentada
     * @throws JsonSerializationException se houver erro na serialização
     */
    public String toJson(Object o) throws JsonSerializationException {
        if (o == null) {
            return "null";
        }

        try {
            Map<String, Object> fieldMap = new HashMap<>();
            Field[] fields = o.getClass().getDeclaredFields();

            for (Field field : fields) {
                field.setAccessible(true);
                Object value = field.get(o);
                fieldMap.put(field.getName(), value);
            }

            return objectMapper.writeValueAsString(fieldMap);

        } catch (Exception e) {
            throw new JsonSerializationException("Erro ao serializar objeto para JSON: " + e.getMessage(), e);
        }
    }
}