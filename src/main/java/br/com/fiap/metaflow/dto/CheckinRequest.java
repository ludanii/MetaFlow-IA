package br.com.fiap.metaflow.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

public record CheckinRequest(
                @NotNull(message = "O ID do usuário é obrigatório.") Long usuarioId,
                @NotNull(message = "O nível de humor é obrigatório.") 
                @PositiveOrZero(message = "Seu nível de humor deve ser positivo ou zero.") 
                @Max(value = 5, message = "Seu nível de humor deve estar em um intervalo entre 0 - 5.")  Integer humor,
                @NotNull(message = "O nível qualidade de sono é obrigatória.") 
                @PositiveOrZero(message = "Seu nível de qualidade de sono  deve ser positivo ou zero.") 
                @Max(value = 5, message = "Seu nível de qualidade de sono deve estar em um intervalo entre 0 - 5.") Integer qualidadeSono,
                @NotNull(message = "O nível de estresse é obrigatório.") 
                @PositiveOrZero(message = "Seu nível de estresse deve ser positivo ou zero.") 
                @Max(value = 5, message = "Seu nível de estresse deve estar em um intervalo entre 0 - 5.") Integer nivelEstresse,
                @NotNull(message = "O nível de produtividade é obrigatório.") 
                @PositiveOrZero(message = "Seu nível de produtividade deve ser positivo ou zero.") 
                @Max(value = 5, message = "Seu nível de produtividade deve estar em um intervalo entre 0 - 5.") Integer produtividade,
                Integer tempoTrabalho,
                Integer tempoAprendizado,
                Integer tempoLazer,
                @Size(max = 200, message = "As anotações não podem exceder 200 caracteres") String anotacoes) {
}