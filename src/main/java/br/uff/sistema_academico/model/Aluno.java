package br.uff.sistema_academico.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Aluno {
    @Id
    private String matricula;
    private String nome;
    private String curso;
    private int periodo;
    @ManyToOne
    @JoinColumn(name = "turma_id")
    private Turma turma;

    //Construtor
    public Aluno(String matricula, String nome, String curso, int periodo){
        this.matricula = matricula;
        this.nome = nome;
        this.curso = curso;
        this.periodo = periodo;
    }

    public Aluno(){}

    //Getters e Setters
    public String getMatricula(){
        return matricula;
    }

    public void setMatricula(String matricula){
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    public int getPeriodo() {
        return periodo;
    }

    public void setPeriodo(int periodo) {
        this.periodo = periodo;
    }

    public Turma getTurma() {
        return turma;
    }

    public void setTurma(Turma turma) {
        this.turma = turma;
    }
}
