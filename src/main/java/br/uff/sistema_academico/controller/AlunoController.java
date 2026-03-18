package br.uff.sistema_academico.controller;

import br.uff.sistema_academico.model.Aluno;
import br.uff.sistema_academico.service.AlunoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/alunos")
public class AlunoController {
    private AlunoService alunoService;

    public AlunoController(AlunoService alunoService){
        this.alunoService = alunoService;
    }

    @PostMapping
    public ResponseEntity<Aluno> cadastrar(@RequestBody Aluno aluno){
        alunoService.adicionarAluno(aluno);
        return ResponseEntity.status(HttpStatus.CREATED).body(aluno);
    }
    @GetMapping
    public ResponseEntity<List<Aluno>> listar(){
        List<Aluno> alunos = alunoService.listarTodos();
        return ResponseEntity.status(HttpStatus.OK).body(alunos);
    }

    @GetMapping("/{matricula}")
    public ResponseEntity<Aluno> buscarPorMatricula(@PathVariable String matricula){
        try{
            Aluno aluno = alunoService.buscarPorMatricula(matricula);
            return ResponseEntity.status(HttpStatus.OK).body(aluno);
        } catch (IllegalArgumentException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PutMapping("/{matricula}")
    public ResponseEntity<Aluno> atualizar (@PathVariable String matricula, @RequestBody Aluno alunoAtualizado){
        try{
            Aluno alunoNovo = alunoService.atualizarAluno(matricula, alunoAtualizado);
            return ResponseEntity.status(HttpStatus.OK).body(alunoNovo);
        } catch (IllegalArgumentException e)  {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @DeleteMapping("/{matricula}")
    public ResponseEntity<Void> deletar (@PathVariable String matricula){
        try{
            alunoService.deletarAluno(matricula);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (IllegalArgumentException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
