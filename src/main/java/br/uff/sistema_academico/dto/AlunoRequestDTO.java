package br.uff.sistema_academico.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AlunoRequestDTO(
        @NotBlank(message = "A matrícula não pode estar em branco")
        String matricula,
        @NotBlank(message = "O nome não pode estar em branco")
        String nome,
        @NotBlank(message = "O curso não pode estar em branco")
        String curso,
        @Min(value = 1, message = "O perido deve ser no mínimo 1")
        int periodo,
        @NotNull(message = "O Id da turma não pode ser vazio")
        Long turmaId) {
}
