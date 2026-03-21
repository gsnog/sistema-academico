package br.uff.sistema_academico.dto;

import br.uff.sistema_academico.model.Turma;

public record TurmaResponseDTO(Long id, String nomeDaDisciplina) {

    public TurmaResponseDTO(Turma turma){
        this(turma.getId(), turma.getNomeDaDisciplina());
    }

}
