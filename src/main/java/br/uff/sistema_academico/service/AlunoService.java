package br.uff.sistema_academico.service;

import br.uff.sistema_academico.dto.AlunoRequestDTO;
import br.uff.sistema_academico.dto.AlunoResponseDTO;
import br.uff.sistema_academico.model.Aluno;
import br.uff.sistema_academico.model.Turma;
import br.uff.sistema_academico.repository.AlunoRepository;
import br.uff.sistema_academico.repository.TurmaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {
    private final AlunoRepository repository;
    private final TurmaRepository turmaRepository;

    public AlunoService(AlunoRepository repository, TurmaRepository turmaRepository){
        this.repository = repository;
        this.turmaRepository = turmaRepository;
    }

    public AlunoResponseDTO adicionarAluno(AlunoRequestDTO dto){
        Aluno alunoNovo = new Aluno(dto.matricula(), dto.nome(), dto.curso(), dto.periodo());
        if (dto.turmaId() != null){
            Turma turmaEncontrada = turmaRepository.findById(dto.turmaId()).orElseThrow(() -> new IllegalArgumentException("Turma informada não existe no sistema."));
            alunoNovo.setTurma(turmaEncontrada);
        }
        repository.save(alunoNovo);
        return new AlunoResponseDTO(alunoNovo);
    }

    public List<AlunoResponseDTO> listarTodos(){
        return repository.findAll().stream().map(AlunoResponseDTO::new).toList();
    }

    private Aluno buscarEntidade(String matricula){
        return repository.findById(matricula).orElseThrow(() -> new IllegalArgumentException("Aluno não cadastrado"));
    }

    public AlunoResponseDTO buscarPorMatricula(String matricula){
        return new AlunoResponseDTO(buscarEntidade(matricula));
    }

    public AlunoResponseDTO atualizarAluno(String matricula, AlunoRequestDTO dto){
        Aluno alunoExistente = buscarEntidade(matricula);
        alunoExistente.setPeriodo(dto.periodo());
        alunoExistente.setCurso(dto.curso());
        alunoExistente.setNome(dto.nome());
        if (dto.turmaId() != null){
            Turma turmaEncontrada = turmaRepository.findById(dto.turmaId()).orElseThrow(() -> new IllegalArgumentException("Turma não encontrada."));
            alunoExistente.setTurma(turmaEncontrada);
        }
        repository.save(alunoExistente);
        return new AlunoResponseDTO(alunoExistente);
    }

    public void deletarAluno(String matricula){
        Aluno alunoDeletado = buscarEntidade(matricula);
        repository.delete(alunoDeletado);
    }
}
