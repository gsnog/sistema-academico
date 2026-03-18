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

    public Aluno atualizarAluno(String matricula, Aluno alunoAtualizado){
        Aluno alunoExistente = buscarPorMatricula(matricula);
        alunoExistente.setPeriodo(alunoAtualizado.getPeriodo());
        alunoExistente.setCurso(alunoAtualizado.getCurso());
        alunoExistente.setNome(alunoAtualizado.getNome());
        return alunoExistente;
    }

    public void deletarAluno(String matricula){
        Aluno alunoDeletado = buscarPorMatricula(matricula);
        this.alunos.remove(alunoDeletado);
    }
}
