package com.reflection.integration;

import com.reflection.domain.Filme;
import com.reflection.domain.FilmeDTO;
import com.reflection.serializer.ObjectToJson;
import com.reflection.transformer.Transformator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Teste de integração completo: Entidade -> DTO -> JSON
 */
class IntegrationTest {

    private Transformator transformator;
    private ObjectToJson objectToJson;

    @BeforeEach
    void setUp() {
        transformator = new Transformator();
        objectToJson = new ObjectToJson();
    }

    @Test
    void shouldTransformEntityToDtoAndSerializeToJson() {
        Filme filme = new Filme(
            999L,
            "O Poderoso Chefão",
            "Francis Ford Coppola",
            1972,
            "Drama",
            9.2,
            LocalDate.of(1972, 3, 24),
            "topSecret123",
            true
        );

        FilmeDTO filmeDTO = transformator.transform(filme);
        String json = objectToJson.toJson(filmeDTO);

        assertNotNull(filmeDTO);
        assertNotNull(json);

        assertTrue(json.contains("O Poderoso Chefão"));
        assertTrue(json.contains("Francis Ford Coppola"));
        assertTrue(json.contains("1972"));
        assertTrue(json.contains("Drama"));
        assertTrue(json.contains("9.2"));

        assertFalse(json.contains("999"));
        assertFalse(json.contains("topSecret123"));
        
        System.out.println("JSON gerado:");
        System.out.println(json);
    }
}