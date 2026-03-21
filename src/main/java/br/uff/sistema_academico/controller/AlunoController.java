package br.uff.sistema_academico.controller;

import br.uff.sistema_academico.dto.AlunoRequestDTO;
import br.uff.sistema_academico.dto.AlunoResponseDTO;
import br.uff.sistema_academico.model.Aluno;
import br.uff.sistema_academico.service.AlunoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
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
    public ResponseEntity<AlunoResponseDTO> cadastrar(@Valid @RequestBody AlunoRequestDTO dto){
        AlunoResponseDTO alunoSalvo = alunoService.adicionarAluno(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(alunoSalvo);
    }
    @GetMapping
    public ResponseEntity<List<AlunoResponseDTO>> listar(){
        List<AlunoResponseDTO> alunos = alunoService.listarTodos();
        return ResponseEntity.status(HttpStatus.OK).body(alunos);
    }

    @Operation(summary = "Busca um aluno específico", description = "Realiza a busca no banco de dados através da matrícula única do aluno.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Aluno encontrado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Aluno não encontrado no sistema")
    })
    @GetMapping("/{matricula}")
    public ResponseEntity<AlunoResponseDTO> buscarPorMatricula(@PathVariable String matricula){
        try{
            AlunoResponseDTO aluno = alunoService.buscarPorMatricula(matricula);
            return ResponseEntity.status(HttpStatus.OK).body(aluno);
        } catch (IllegalArgumentException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PutMapping("/{matricula}")
    public ResponseEntity<AlunoResponseDTO> atualizar (@PathVariable String matricula, @Valid @RequestBody AlunoRequestDTO dto){
        try{
            AlunoResponseDTO alunoNovo = alunoService.atualizarAluno(matricula, dto);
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
