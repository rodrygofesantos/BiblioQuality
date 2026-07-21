package br.edu.faculdade.biblioquality.repository;

import br.edu.faculdade.biblioquality.model.Livro;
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
public class LivroRepository {
    private final JdbcTemplate jdbcTemplate;

    public LivroRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Livro> rowMapper = (rs, rowNum) -> {
        Livro livro = new Livro();
        livro.setId(rs.getLong("id"));
        livro.setTitulo(rs.getString("titulo"));
        livro.setAutor(rs.getString("autor"));
        livro.setIsbn(rs.getString("isbn"));
        livro.setCategoria(rs.getString("categoria"));
        livro.setQuantidadeDisponivel(rs.getInt("quantidade_disponivel"));
        livro.setSituacao(rs.getString("situacao"));
        return livro;
    };

    public Livro save(Livro livro) {
        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement("INSERT INTO livros (titulo, autor, isbn, categoria, quantidade_disponivel, situacao) VALUES (?, ?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, livro.getTitulo());
            ps.setString(2, livro.getAutor());
            ps.setString(3, livro.getIsbn());
            ps.setString(4, livro.getCategoria());
            ps.setInt(5, livro.getQuantidadeDisponivel());
            ps.setString(6, livro.getSituacao());
            return ps;
        }, keyHolder);
        livro.setId(keyHolder.getKey().longValue());
        return livro;
    }

    public List<Livro> findAll() {
        return jdbcTemplate.query("SELECT * FROM livros ORDER BY id", rowMapper);
    }

    public Optional<Livro> findById(Long id) {
        List<Livro> livros = jdbcTemplate.query("SELECT * FROM livros WHERE id = ?", rowMapper, id);
        return livros.isEmpty() ? Optional.empty() : Optional.of(livros.get(0));
    }

    public List<Livro> search(String term) {
        return jdbcTemplate.query("SELECT * FROM livros WHERE titulo LIKE '%" + term + "%' OR autor LIKE '%" + term + "%' OR categoria LIKE '%" + term + "%'", rowMapper);
    }

    public void update(Livro livro) {
        jdbcTemplate.update("UPDATE livros SET titulo = ?, autor = ?, isbn = ?, categoria = ?, quantidade_disponivel = ?, situacao = ? WHERE id = ?",
                livro.getTitulo(), livro.getAutor(), livro.getIsbn(), livro.getCategoria(), livro.getQuantidadeDisponivel(), livro.getSituacao(), livro.getId());
    }

    public void delete(Long id) {
        jdbcTemplate.update("DELETE FROM livros WHERE id = ?", id);
    }

    public void decreaseStock(Long id) {
        jdbcTemplate.update("UPDATE livros SET quantidade_disponivel = quantidade_disponivel - 1 WHERE id = ?", id);
    }

    public void increaseStock(Long id) {
        jdbcTemplate.update("UPDATE livros SET quantidade_disponivel = quantidade_disponivel + 1 WHERE id = ?", id);
    }
}
