package br.uff.sistema_academico.controller;

import br.uff.sistema_academico.dto.TurmaRequestDTO;
import br.uff.sistema_academico.dto.TurmaResponseDTO;
import br.uff.sistema_academico.service.TurmaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/turmas")
public class TurmaController {
    private TurmaService turmaService;

    public TurmaController(TurmaService turmaService){
        this.turmaService = turmaService;
    }

    @PostMapping
    public ResponseEntity<TurmaResponseDTO> adicionarTurma (@Valid @RequestBody TurmaRequestDTO dto){
        TurmaResponseDTO turmaSalva = turmaService.adicionarTurma(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(turmaSalva);
    }

    @GetMapping
    public ResponseEntity<List<TurmaResponseDTO>> listarTodasTurmas(){
        List<TurmaResponseDTO> todasTurmas = turmaService.listarTodos();
        return ResponseEntity.status(HttpStatus.OK).body(todasTurmas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TurmaResponseDTO> listarPorId(@PathVariable Long id){
        try {
            TurmaResponseDTO turmaEncontrada = turmaService.buscarPorId(id);
            return ResponseEntity.status(HttpStatus.OK).body(turmaEncontrada);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<TurmaResponseDTO> atualizarTurma(@PathVariable Long id, @Valid @RequestBody TurmaRequestDTO dto){
        try {
            TurmaResponseDTO turmaAtuazalida = turmaService.atualizarTurma(id, dto);
            return ResponseEntity.status(HttpStatus.OK).body(turmaAtuazalida);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTurma(@PathVariable Long id){
        try {
            turmaService.deletarTurma(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
