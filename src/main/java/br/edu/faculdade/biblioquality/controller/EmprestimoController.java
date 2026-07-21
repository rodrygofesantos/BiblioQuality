package br.edu.faculdade.biblioquality.controller;

import br.edu.faculdade.biblioquality.dto.EmprestimoRequest;
import br.edu.faculdade.biblioquality.model.Emprestimo;
import br.edu.faculdade.biblioquality.service.BibliotecaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class EmprestimoController {
    private final BibliotecaService service;

    public EmprestimoController(BibliotecaService service) {
        this.service = service;
    }

    @PostMapping("/emprestimos")
    public ResponseEntity<Emprestimo> criar(@Valid @RequestBody EmprestimoRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.realizarEmprestimo(request));
    }

    @PostMapping("/emprestimos/{id}/devolver")
    public ResponseEntity<Emprestimo> devolver(@PathVariable Long id) {
        return ResponseEntity.ok(service.registrarDevolucao(id));
    }

    @GetMapping("/emprestimos")
    public List<Emprestimo> listar() {
        return service.listarEmprestimos();
    }

    @GetMapping("/emprestimos/atrasados")
    public List<Emprestimo> atrasados() {
        return service.listarEmprestimosAtrasados();
    }

    @GetMapping("/emprestimos/relatorio")
    public List<Map<String, Object>> relatorio() {
        return service.gerarRelatorio();
    }

    @GetMapping("/indicadores")
    public Map<String, Object> indicadores() {
        return service.gerarIndicadores();
    }

    @GetMapping("/demo")
    public Map<String, String> demo() {
        return Map.of("token", service.gerarTokenDemo(), "hash", service.gerarHashDemo("senha-apenas-para-aula"));
    }
}
