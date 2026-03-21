package br.uff.sistema_academico.repository;

import br.uff.sistema_academico.model.Turma;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TurmaRepository extends JpaRepository<Turma, Long> {
}
