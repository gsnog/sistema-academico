package br.uff.sistema_academico.dto;

import br.uff.sistema_academico.model.Aluno;

public record AlunoResponseDTO(String matricula, String nome, String curso, int periodo, String discipplina) {

    public AlunoResponseDTO(Aluno aluno){
        this(aluno.getMatricula(), aluno.getNome(), aluno.getCurso(), aluno.getPeriodo(), aluno.getTurma() != null ? aluno.getTurma().getNomeDaDisciplina() : "Sem turma");
    }
}
