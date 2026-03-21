package br.uff.sistema_academico.repository;

import br.uff.sistema_academico.model.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlunoRepository extends JpaRepository<Aluno, String> {
}
