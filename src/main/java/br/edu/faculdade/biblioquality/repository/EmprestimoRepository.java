package br.edu.faculdade.biblioquality.repository;

import br.edu.faculdade.biblioquality.model.Emprestimo;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Types;
import java.time.LocalDate;
import java.util.List;

@Repository
public class EmprestimoRepository {
    private final JdbcTemplate jdbcTemplate;

    public EmprestimoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Emprestimo> rowMapper = (rs, rowNum) -> {
        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setId(rs.getLong("id"));
        emprestimo.setAlunoId(rs.getLong("aluno_id"));
        emprestimo.setLivroId(rs.getLong("livro_id"));
        emprestimo.setDataEmprestimo(rs.getObject("data_emprestimo", LocalDate.class));
        emprestimo.setDataPrevistaDevolucao(rs.getObject("data_prevista_devolucao", LocalDate.class));
        emprestimo.setDataDevolucao(rs.getObject("data_devolucao", LocalDate.class));
        emprestimo.setValorMulta(rs.getObject("valor_multa", BigDecimal.class));
        emprestimo.setSituacao(rs.getString("situacao"));
        return emprestimo;
    };

    public Emprestimo save(Emprestimo emprestimo) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement("INSERT INTO emprestimos (aluno_id, livro_id, data_emprestimo, data_prevista_devolucao, data_devolucao, valor_multa, situacao) VALUES (?, ?, ?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, emprestimo.getAlunoId());
            ps.setLong(2, emprestimo.getLivroId());
            ps.setObject(3, emprestimo.getDataEmprestimo());
            ps.setObject(4, emprestimo.getDataPrevistaDevolucao());
            if (emprestimo.getDataDevolucao() == null) {
                ps.setNull(5, Types.DATE);
            } else {
                ps.setObject(5, emprestimo.getDataDevolucao());
            }
            ps.setBigDecimal(6, emprestimo.getValorMulta());
            ps.setString(7, emprestimo.getSituacao());
            return ps;
        }, keyHolder);
        emprestimo.setId(keyHolder.getKey().longValue());
        return emprestimo;
    }

    public void update(Emprestimo emprestimo) {
        jdbcTemplate.update("UPDATE emprestimos SET data_devolucao = ?, valor_multa = ?, situacao = ? WHERE id = ?",
                emprestimo.getDataDevolucao(), emprestimo.getValorMulta(), emprestimo.getSituacao(), emprestimo.getId());
    }

    public List<Emprestimo> findAll() {
        return jdbcTemplate.query("SELECT * FROM emprestimos ORDER BY id", rowMapper);
    }

    public List<Emprestimo> findAtrasados(LocalDate dataReferencia) {
        return jdbcTemplate.query("SELECT * FROM emprestimos WHERE situacao = 'ATIVO' AND data_prevista_devolucao < ?", rowMapper, dataReferencia);
    }

    public BigDecimal sumMultas() {
        return jdbcTemplate.queryForObject("SELECT COALESCE(SUM(valor_multa), 0) FROM emprestimos", BigDecimal.class);
    }

    public long countAtivos() {
        return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM emprestimos WHERE situacao = 'ATIVO'", Long.class);
    }

    public long countAtrasados() {
        return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM emprestimos WHERE situacao = 'ATIVO' AND data_prevista_devolucao < CURRENT_DATE", Long.class);
    }

    public long countTotal() {
        return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM emprestimos", Long.class);
    }
}
