package com.reflection.serializer;

import com.reflection.domain.Filme;
import com.reflection.domain.FilmeDTO;
import com.reflection.transformer.Transformator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes para ObjectToJson
 */
class ObjectToJsonTest {

    private ObjectToJson objectToJson;
    private Transformator transformator;

    @BeforeEach
    void setUp() {
        objectToJson = new ObjectToJson();
        transformator = new Transformator();
    }

    @Test
    void shouldSerializeToJson() {
        Filme filme = new Filme(
            1L,
            "Pulp Fiction",
            "Quentin Tarantino",
            1994,
            "Crime",
            8.9,
            LocalDate.of(1994, 10, 14),
            "secretPassword",
            true
        );
        
        FilmeDTO filmeDTO = transformator.transform(filme);

        // When
        String json = objectToJson.toJson(filmeDTO);

        // Then
        assertNotNull(json);
        assertFalse(json.trim().isEmpty());
        
        // Valida presença de chaves/valores no JSON
        assertTrue(json.contains("\"titulo\""));
        assertTrue(json.contains("\"Pulp Fiction\""));
        assertTrue(json.contains("\"diretor\""));
        assertTrue(json.contains("\"Quentin Tarantino\""));
        assertTrue(json.contains("\"anoLancamento\""));
        assertTrue(json.contains("1994"));
        assertTrue(json.contains("\"genero\""));
        assertTrue(json.contains("\"Crime\""));
        assertTrue(json.contains("\"nota\""));
        assertTrue(json.contains("8.9"));
        assertTrue(json.contains("\"ativo\""));
        assertTrue(json.contains("true"));
        
        // Verifica que está indentado
        assertTrue(json.contains("\n"));
        assertTrue(json.contains("  "));
    }

    @Test
    void shouldHandleNullInput() {
        // When
        String json = objectToJson.toJson(null);

        // Then
        assertEquals("null", json);
    }

    @Test
    void shouldSerializeEmptyObject() {
        // Given
        Object emptyObject = new Object();

        // When
        String json = objectToJson.toJson(emptyObject);

        // Then
        assertNotNull(json);
        assertEquals("{ }", json);
    }
}