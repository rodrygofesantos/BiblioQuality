package br.edu.faculdade.biblioquality.dto;

import jakarta.validation.constraints.NotNull;

public class EmprestimoRequest {
    @NotNull
    private Long alunoId;
    @NotNull
    private Long livroId;

    public Long getAlunoId() { return alunoId; }
    public void setAlunoId(Long alunoId) { this.alunoId = alunoId; }
    public Long getLivroId() { return livroId; }
    public void setLivroId(Long livroId) { this.livroId = livroId; }
}
