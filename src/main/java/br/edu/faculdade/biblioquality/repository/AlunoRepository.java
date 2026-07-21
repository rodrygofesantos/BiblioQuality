package br.edu.faculdade.biblioquality.repository;

import br.edu.faculdade.biblioquality.model.Aluno;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class AlunoRepository {
    private final JdbcTemplate jdbcTemplate;

    public AlunoRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Aluno> rowMapper = (rs, rowNum) -> {
        Aluno aluno = new Aluno();
        aluno.setId(rs.getLong("id"));
        aluno.setNome(rs.getString("nome"));
        aluno.setMatricula(rs.getString("matricula"));
        aluno.setCurso(rs.getString("curso"));
        aluno.setEmail(rs.getString("email"));
        aluno.setSituacao(rs.getString("situacao"));
        return aluno;
    };

    public Aluno save(Aluno aluno) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement("INSERT INTO alunos (nome, matricula, curso, email, situacao) VALUES (?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, aluno.getNome());
            ps.setString(2, aluno.getMatricula());
            ps.setString(3, aluno.getCurso());
            ps.setString(4, aluno.getEmail());
            ps.setString(5, aluno.getSituacao());
            return ps;
        }, keyHolder);
        aluno.setId(keyHolder.getKey().longValue());
        return aluno;
    }

    public List<Aluno> findAll() {
        return jdbcTemplate.query("SELECT * FROM alunos ORDER BY id", rowMapper);
    }

    public Optional<Aluno> findById(Long id) {
        List<Aluno> alunos = jdbcTemplate.query("SELECT * FROM alunos WHERE id = ?", rowMapper, id);
        return alunos.isEmpty() ? Optional.empty() : Optional.of(alunos.get(0));
    }

    public long countAtivos() {
        return jdbcTemplate.queryForObject("SELECT COUNT(*) FROM alunos WHERE situacao = 'ATIVO'", Long.class);
    }
}
