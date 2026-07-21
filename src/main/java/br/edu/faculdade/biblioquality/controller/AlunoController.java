package br.edu.faculdade.biblioquality.controller;

import br.edu.faculdade.biblioquality.dto.AlunoRequest;
import br.edu.faculdade.biblioquality.model.Aluno;
import br.edu.faculdade.biblioquality.service.BibliotecaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alunos")
public class AlunoController {
    private final BibliotecaService service;

    public AlunoController(BibliotecaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Aluno> criar(@Valid @RequestBody AlunoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.cadastrarAluno(request));
    }

    @GetMapping
    public List<Aluno> listar() {
        return service.listarAlunos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Aluno> buscar(@PathVariable Long id) {
        Aluno aluno = service.buscarAlunoPorId(id);
        return aluno == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(aluno);
    }
}
