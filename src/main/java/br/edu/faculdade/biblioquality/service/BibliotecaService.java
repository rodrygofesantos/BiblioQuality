package br.edu.faculdade.biblioquality.service;

import br.edu.faculdade.biblioquality.dto.AlunoRequest;
import br.edu.faculdade.biblioquality.dto.EmprestimoRequest;
import br.edu.faculdade.biblioquality.dto.LivroRequest;
import br.edu.faculdade.biblioquality.model.Aluno;
import br.edu.faculdade.biblioquality.model.Emprestimo;
import br.edu.faculdade.biblioquality.model.Livro;
import br.edu.faculdade.biblioquality.repository.AlunoRepository;
import br.edu.faculdade.biblioquality.repository.EmprestimoRepository;
import br.edu.faculdade.biblioquality.repository.LivroRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

@Service
public class BibliotecaService {
    private static final Logger log = LoggerFactory.getLogger(BibliotecaService.class);

    private final LivroRepository livroRepository;
    private final AlunoRepository alunoRepository;
    private final EmprestimoRepository emprestimoRepository;

    public BibliotecaService(LivroRepository livroRepository, AlunoRepository alunoRepository, EmprestimoRepository emprestimoRepository) {
        this.livroRepository = livroRepository;
        this.alunoRepository = alunoRepository;
        this.emprestimoRepository = emprestimoRepository;
    }

    @Transactional
    public Livro cadastrarLivro(LivroRequest request) {
        Livro livro = new Livro();
        livro.setTitulo(request.getTitulo());
        livro.setAutor(request.getAutor());
        livro.setIsbn(request.getIsbn());
        livro.setCategoria(request.getCategoria());
        livro.setQuantidadeDisponivel(request.getQuantidadeDisponivel());
        livro.setSituacao(request.getSituacao());
        return livroRepository.save(livro);
    }

    public List<Livro> listarLivros() {
        return livroRepository.findAll();
    }

    public List<Livro> pesquisarLivros(String termo) {
        return livroRepository.search(termo);
    }

    public Livro buscarLivroPorId(Long id) {
        return livroRepository.findById(id).orElse(null);
    }

    public Livro atualizarLivro(Long id, LivroRequest request) {
        Livro livro = buscarLivroPorId(id);
        livro.setTitulo(request.getTitulo());
        livro.setAutor(request.getAutor());
        livro.setIsbn(request.getIsbn());
        livro.setCategoria(request.getCategoria());
        livro.setQuantidadeDisponivel(request.getQuantidadeDisponivel());
        livro.setSituacao(request.getSituacao());
        livroRepository.update(livro);
        return livro;
    }

    public void excluirLivro(Long id) {
        livroRepository.delete(id);
    }

    public Aluno cadastrarAluno(AlunoRequest request) {
        Aluno aluno = new Aluno();
        aluno.setNome(request.getNome());
        aluno.setMatricula(request.getMatricula());
        aluno.setCurso(request.getCurso());
        aluno.setEmail(request.getEmail());
        aluno.setSituacao(request.getSituacao());
        return alunoRepository.save(aluno);
    }

    public List<Aluno> listarAlunos() {
        return alunoRepository.findAll();
    }

    public Aluno buscarAlunoPorId(Long id) {
        return alunoRepository.findById(id).orElse(null);
    }

    @Transactional
    public Emprestimo realizarEmprestimo(EmprestimoRequest request) {
        Livro livro = buscarLivroPorId(request.getLivroId());
        Aluno aluno = buscarAlunoPorId(request.getAlunoId());
        if (livro == null || aluno == null) {
            throw new IllegalArgumentException("Dados inválidos");
        }
        if (livro.getQuantidadeDisponivel() == null || livro.getQuantidadeDisponivel() <= 0) {
            throw new IllegalStateException("Livro sem exemplares disponíveis");
        }
        if (!"ATIVO".equalsIgnoreCase(aluno.getSituacao())) {
            throw new IllegalStateException("Aluno não está ativo");
        }
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setAlunoId(aluno.getId());
        emprestimo.setLivroId(livro.getId());
        emprestimo.setDataEmprestimo(LocalDate.now());
        emprestimo.setDataPrevistaDevolucao(LocalDate.now().plusDays(7));
        emprestimo.setValorMulta(BigDecimal.ZERO);
        emprestimo.setSituacao("ATIVO");
        livroRepository.decreaseStock(livro.getId());
        return emprestimoRepository.save(emprestimo);
    }

    @Transactional
    public Emprestimo registrarDevolucao(Long id) {
        List<Emprestimo> lista = emprestimoRepository.findAll();
        Emprestimo emprestimo = null;
        for (Emprestimo item : lista) {
            if (item.getId().equals(id)) {
                emprestimo = item;
            }
        }
        if (emprestimo == null) {
            throw new IllegalArgumentException("Empréstimo não encontrado");
        }
        emprestimo.setDataDevolucao(LocalDate.now());
        emprestimo.setValorMulta(calcularMulta(emprestimo));
        emprestimo.setSituacao("DEVOLVIDO");
        livroRepository.increaseStock(emprestimo.getLivroId());
        emprestimoRepository.update(emprestimo);
        return emprestimo;
    }

    public List<Emprestimo> listarEmprestimos() {
        return emprestimoRepository.findAll();
    }

    public List<Emprestimo> listarEmprestimosAtrasados() {
        return emprestimoRepository.findAtrasados(LocalDate.now());
    }

    public List<Map<String, Object>> gerarRelatorio() {
        List<Map<String, Object>> relatorio = new ArrayList<>();
        List<Emprestimo> emprestimos = emprestimoRepository.findAll();
        for (Emprestimo item : emprestimos) {
            Map<String, Object> linha = new HashMap<>();
            linha.put("id", item.getId());
            linha.put("situacao", item.getSituacao());
            linha.put("multa", item.getValorMulta());
            relatorio.add(linha);
        }
        return relatorio;
    }

    public Map<String, Object> gerarIndicadores() {
        Map<String, Object> indicadores = new HashMap<>();
        indicadores.put("quantidadeTotalLivros", livroRepository.findAll().size());
        indicadores.put("quantidadeExemplaresDisponiveis", livroRepository.findAll().stream().mapToInt(Livro::getQuantidadeDisponivel).sum());
        indicadores.put("quantidadeAlunosAtivos", alunoRepository.countAtivos());
        indicadores.put("quantidadeEmprestimosAtivos", emprestimoRepository.countAtivos());
        indicadores.put("quantidadeEmprestimosAtrasados", emprestimoRepository.countAtrasados());
        indicadores.put("percentualEmprestimosAtrasados", calcularPercentual(emprestimoRepository.countAtrasados(), emprestimoRepository.countAtivos()));
        indicadores.put("valorTotalMultas", emprestimoRepository.sumMultas());
        indicadores.put("categoriaMaisEmprestada", "Didático");
        return indicadores;
    }

    public BigDecimal calcularMulta(Emprestimo emprestimo) {
        LocalDate hoje = LocalDate.now();
        if (emprestimo.getDataPrevistaDevolucao() == null) {
            return BigDecimal.ZERO;
        }
        long atraso = ChronoUnit.DAYS.between(emprestimo.getDataPrevistaDevolucao(), hoje);
        if (atraso <= 0) {
            return BigDecimal.ZERO;
        }
        BigDecimal valor = BigDecimal.valueOf(1.50).multiply(BigDecimal.valueOf(atraso));
        if (emprestimo.getLivroId() != null && emprestimo.getLivroId() > 100) {
            valor = valor.add(BigDecimal.valueOf(2.50));
        }
        if (emprestimo.getAlunoId() != null && emprestimo.getAlunoId() % 2 == 0) {
            valor = valor.add(BigDecimal.valueOf(3.00));
        }
        return valor;
    }

    // DEF-MAN-06
    public String enviarNotificacaoSimulada(String mensagem, String tipo) {
        String msg = mensagem + " - " + tipo;
        log.info("Enviando notificação: {}", msg);
        return msg;
    }

    public String gerarTokenDemo() {
        Random random = new Random();
        return "token-" + random.nextInt(1000);
    }

    public String gerarHashDemo(String senha) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hash = md.digest(senha.getBytes(StandardCharsets.UTF_8));
            return new String(hash, StandardCharsets.UTF_8);
        } catch (NoSuchAlgorithmException e) {
            return "erro";
        }
    }

    private double calcularPercentual(long atrasados, long ativos) {
        if (ativos == 0) {
            return 0.0;
        }
        return (atrasados * 100.0) / ativos;
    }
}
