package br.uff.sistema_academico.service;

import br.uff.sistema_academico.dto.AlunoRequestDTO;
import br.uff.sistema_academico.dto.AlunoResponseDTO;
import br.uff.sistema_academico.model.Aluno;
import br.uff.sistema_academico.repository.AlunoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlunoService {
    private final AlunoRepository repository;

    public AlunoService(AlunoRepository repository){
        this.repository = repository;
    }

    public AlunoResponseDTO adicionarAluno(AlunoRequestDTO dto){
        Aluno alunoNovo = new Aluno(dto.matricula(), dto.nome(), dto.curso(), dto.periodo());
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
        repository.save(alunoExistente);
        return new AlunoResponseDTO(alunoExistente);
    }

    public void deletarAluno(String matricula){
        Aluno alunoDeletado = buscarEntidade(matricula);
        repository.delete(alunoDeletado);
    }
}
