package br.edu.faculdade.biblioquality;

import br.edu.faculdade.biblioquality.dto.AlunoRequest;
import br.edu.faculdade.biblioquality.dto.EmprestimoRequest;
import br.edu.faculdade.biblioquality.dto.LivroRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("local")
class LibraryFlowIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldCreateBookAndListIt() throws Exception {
        LivroRequest request = new LivroRequest();
        request.setTitulo("Teste de Integração");
        request.setAutor("Autor Teste");
        request.setIsbn("ISBN-TESTE-1");
        request.setCategoria("Didático");
        request.setQuantidadeDisponivel(2);
        request.setSituacao("DISPONIVEL");

        mockMvc.perform(post("/api/livros")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated());

        mockMvc.perform(get("/api/livros"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(greaterThan(0))));
    }

    @Test
    void shouldCreateStudentAndBorrowBook() throws Exception {
        AlunoRequest alunoRequest = new AlunoRequest();
        alunoRequest.setNome("Maria Teste");
        alunoRequest.setMatricula("MAT-1001");
        alunoRequest.setCurso("Engenharia");
        alunoRequest.setEmail("maria@teste.edu");
        alunoRequest.setSituacao("ATIVO");

        String alunoResponse = mockMvc.perform(post("/api/alunos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(alunoRequest)))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        Long alunoId = objectMapper.readTree(alunoResponse).get("id").asLong();

        EmprestimoRequest emprestimoRequest = new EmprestimoRequest();
        emprestimoRequest.setAlunoId(alunoId);
        emprestimoRequest.setLivroId(1L);

        mockMvc.perform(post("/api/emprestimos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(emprestimoRequest)))
                .andExpect(status().isCreated());
    }
}
