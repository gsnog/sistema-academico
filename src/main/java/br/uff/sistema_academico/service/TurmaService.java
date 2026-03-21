package br.uff.sistema_academico.service;

import br.uff.sistema_academico.dto.TurmaRequestDTO;
import br.uff.sistema_academico.dto.TurmaResponseDTO;
import br.uff.sistema_academico.model.Turma;
import br.uff.sistema_academico.repository.TurmaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TurmaService {
    private TurmaRepository turmaRepository;

    public TurmaService(TurmaRepository turmaRepository){
        this.turmaRepository = turmaRepository;
    }

    private Turma buscarEntidade(Long id){
        return turmaRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Turma não encontrada"));
    }

    public TurmaResponseDTO adicionarTurma(TurmaRequestDTO dto){
        Turma turma = new Turma(dto.nomeDaDisciplina());
        turmaRepository.save(turma);
        return new TurmaResponseDTO(turma);
    }

    public List<TurmaResponseDTO> listarTodos(){
        return turmaRepository.findAll().stream().map(TurmaResponseDTO::new).toList();
    }

    public TurmaResponseDTO buscarPorId(Long id){
        return new TurmaResponseDTO(buscarEntidade(id));
    }

    public TurmaResponseDTO atualizarTurma(Long id, TurmaRequestDTO dto){
        Turma turmaAtualizada = buscarEntidade(id);
        turmaAtualizada.setNomeDaDisciplina(dto.nomeDaDisciplina());
        turmaRepository.save(turmaAtualizada);
        return new TurmaResponseDTO(turmaAtualizada);
    }

    public void deletarTurma(Long id){
        Turma turmaDeletada = buscarEntidade(id);
        turmaRepository.delete(turmaDeletada);
    }
}
