package br.edu.faculdade.biblioquality.controller;

import br.edu.faculdade.biblioquality.dto.LivroRequest;
import br.edu.faculdade.biblioquality.model.Livro;
import br.edu.faculdade.biblioquality.service.BibliotecaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livros")
public class LivroController {
    private final BibliotecaService service;

    public LivroController(BibliotecaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Livro> criar(@Valid @RequestBody LivroRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.cadastrarLivro(request));
    }

    @GetMapping
    public List<Livro> listar() {
        return service.listarLivros();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Livro> buscar(@PathVariable Long id) {
        Livro livro = service.buscarLivroPorId(id);
        return livro == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(livro);
    }

    @GetMapping("/pesquisar")
    public List<Livro> pesquisar(@RequestParam(required = false) String titulo,
                                 @RequestParam(required = false) String autor,
                                 @RequestParam(required = false) String categoria) {
        String termo = titulo != null ? titulo : (autor != null ? autor : categoria);
        return service.pesquisarLivros(termo == null ? "" : termo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Livro> atualizar(@PathVariable Long id, @Valid @RequestBody LivroRequest request) {
        return ResponseEntity.ok(service.atualizarLivro(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluirLivro(id);
        return ResponseEntity.noContent().build();
    }
}
