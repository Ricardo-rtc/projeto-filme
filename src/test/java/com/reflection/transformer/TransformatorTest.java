package com.reflection.transformer;

import com.reflection.domain.Filme;
import com.reflection.domain.FilmeDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes para o Transformator genérico
 */
class TransformatorTest {

    private Transformator transformator;
    private Filme filmeOriginal;

    @BeforeEach
    void setUp() {
        transformator = new Transformator();
        filmeOriginal = new Filme(
            1L,
            "Cidade de Deus",
            "Fernando Meirelles",
            2002,
            "Drama",
            8.6,
            LocalDate.of(2002, 8, 30),
            "senha123",
            true
        );
    }

    @Test
    void shouldTransform() {
        FilmeDTO filmeDTO = transformator.transform(filmeOriginal);

        assertNotNull(filmeDTO);
        assertInstanceOf(FilmeDTO.class, filmeDTO);

        assertEquals(filmeOriginal.getTitulo(), filmeDTO.getTitulo());
        assertEquals(filmeOriginal.getDiretor(), filmeDTO.getDiretor());
        assertEquals(filmeOriginal.getAnoLancamento(), filmeDTO.getAnoLancamento());
        assertEquals(filmeOriginal.getGenero(), filmeDTO.getGenero());
        assertEquals(filmeOriginal.getNota(), filmeDTO.getNota());
        assertEquals(filmeOriginal.getDataEstreia(), filmeDTO.getDataEstreia());
        assertEquals(filmeOriginal.getAtivo(), filmeDTO.getAtivo());
    }

    @Test
    void shouldThrowWhenDtoMissing() {
        Object objetoSemDto = new Object() {
            @SuppressWarnings("unused")
            private String campo = "valor";
        };

        TransformationException exception = assertThrows(
            TransformationException.class,
            () -> transformator.transform(objetoSemDto)
        );

        assertTrue(exception.getMessage().contains("Classe DTO não encontrada"));
    }

    @Test
    void shouldThrowWhenInputIsNull() {
        TransformationException exception = assertThrows(
            TransformationException.class,
            () -> transformator.transform(null)
        );

        assertEquals("Input não pode ser nulo", exception.getMessage());
    }

    @Test
    void shouldIgnoreFieldsNotPresentInDto() {

        FilmeDTO filmeDTO = transformator.transform(filmeOriginal);

        assertNotNull(filmeDTO);
        assertEquals("Cidade de Deus", filmeDTO.getTitulo());
        assertEquals("Fernando Meirelles", filmeDTO.getDiretor());
        
    }
}