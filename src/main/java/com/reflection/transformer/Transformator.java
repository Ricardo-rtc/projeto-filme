package com.reflection.transformer;

import java.lang.reflect.Field;

/**
 * Transformador genérico que converte entidades de domínio em DTOs
 * usando Java Reflection
 */
public class Transformator {

    /**
     * Transforma um objeto de entrada em seu DTO correspondente
     * 
     * @param input objeto de entrada (entidade)
     * @param <I> tipo de entrada
     * @param <O> tipo de saída (DTO)
     * @return instância do DTO com campos copiados
     * @throws TransformationException se houver erro na transformação
     */
    @SuppressWarnings("unchecked")
    public <I, O> O transform(I input) throws TransformationException {
        if (input == null) {
            throw new TransformationException("Input não pode ser nulo");
        }

        try {
            // a) Descobre Class<?> source e resolve Class<?> target
            Class<?> source = input.getClass();
            String targetClassName = source.getName() + "DTO";
            Class<?> target = Class.forName(targetClassName);

            // b) Instancia o destino via getDeclaredConstructor().newInstance()
            O outputInstance = (O) target.getDeclaredConstructor().newInstance();

            // c) Percorre getDeclaredFields() de source/target
            Field[] sourceFields = source.getDeclaredFields();
            Field[] targetFields = target.getDeclaredFields();

            for (Field sourceField : sourceFields) {
                for (Field targetField : targetFields) {
                    // Se nome e tipo coincidirem, copia o valor
                    if (sourceField.getName().equals(targetField.getName()) && 
                        sourceField.getType().equals(targetField.getType())) {
                        
                        // d) Usa setAccessible(true) onde necessário
                        sourceField.setAccessible(true);
                        targetField.setAccessible(true);
                        
                        Object value = sourceField.get(input);
                        targetField.set(outputInstance, value);
                        
                        break;
                    }
                }
            }

            return outputInstance;

        } catch (ClassNotFoundException e) {
            throw new TransformationException("Classe DTO não encontrada: " + 
                input.getClass().getName() + "DTO", e);
        } catch (Exception e) {
            throw new TransformationException("Erro durante a transformação: " + e.getMessage(), e);
        }
    }
}