package br.uff.sistema_academico.dto;

import br.uff.sistema_academico.model.Aluno;

public record AlunoResponseDTO(String matricula, String nome, String curso, int periodo) {
    public AlunoResponseDTO(Aluno aluno){
        this(aluno.getMatricula(), aluno.getNome(), aluno.getCurso(), aluno.getPeriodo());
    }
}
