package br.uff.sistema_academico.service;

import br.uff.sistema_academico.model.Aluno;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AlunoService {
    private List<Aluno> alunos;

    public AlunoService() {
        this.alunos = new ArrayList<>();
    }

    public Aluno adicionarAluno(Aluno aluno){
        this.alunos.add(aluno);
        return aluno;
    }

    public List<Aluno> listarTodos(){
        return this.alunos;
    }

    public Aluno buscarPorMatricula(String matricula){
        for (Aluno aluno : this.alunos) {
            if(aluno.getMatricula().equals(matricula)){
                return aluno;
            }
        } throw new IllegalArgumentException("Aluno não encontrado");
    }
}
