# BiblioQuality Lab

## Disciplina
Fundamentos da Engenharia de Qualidade Orientada por Dados

## Repositório
https://github.com/rodrygofesantos/BiblioQuality

> Aviso: este laboratório contém defeitos intencionais, controlados e educacionais. A aplicação é destinada exclusivamente para uso local em ambiente de estudo.

## Objetivo pedagógico
Explorar confiabilidade, segurança e manutenibilidade por meio de dados e evidências produzidos em testes, cobertura, análise estática e execução da aplicação.

## Contexto
Sistema de biblioteca universitária com funcionalidades de cadastro, empréstimo, devolução e indicadores.

## Funcionalidades
- Cadastrar, listar, consultar, atualizar e excluir livros
- Pesquisar por título, autor ou categoria
- Cadastrar e listar alunos
- Realizar empréstimos e devoluções
- Listar empréstimos e atrasados
- Gerar relatório simples
- Consultar indicadores

## Tecnologias
- Java 21
- Spring Boot 3.3.1
- Maven
- H2 Database
- Spring Web, JDBC, Validation
- JUnit 5, Mockito, Spring Boot Test
- JaCoCo

## Pré-requisitos
- Java 21
- Maven 3.9+
- VS Code

## Instalação do Java 21
No macOS com Homebrew:

```bash
brew install openjdk@21
```

## Como clonar
```bash
git clone https://github.com/rodrygofesantos/BiblioQuality.git
cd BiblioQuality
code .
```

## Verificar Java
```bash
java -version
```

## Maven Wrapper
```bash
./mvnw -version
```

## Compilar
```bash
./mvnw clean verify
```

## Executar testes
```bash
./mvnw test
```

## Relatório JaCoCo
O relatório é gerado em:
```text
target/site/jacoco/index.html
```

## Iniciar a aplicação
```bash
./mvnw spring-boot:run -Dspring-boot.run.profiles=local
```

## Encerrar a aplicação
Use Ctrl+C no terminal que está executando a aplicação.

## Console H2
- URL: http://127.0.0.1:8080/h2-console
- JDBC URL: jdbc:h2:mem:biblio
- Usuário: sa
- Senha: (vazia)

## Exemplos de requisição
### Cadastrar livro
```bash
curl -X POST http://127.0.0.1:8080/api/livros \
  -H 'Content-Type: application/json' \
  -d '{"titulo":"Exemplo","autor":"Autor","isbn":"123","categoria":"Didático","quantidadeDisponivel":2,"situacao":"DISPONIVEL"}'
```

### Listar livros
```bash
curl http://127.0.0.1:8080/api/livros
```

### Criar aluno
```bash
curl -X POST http://127.0.0.1:8080/api/alunos \
  -H 'Content-Type: application/json' \
  -d '{"nome":"Aluno Demo","matricula":"MAT-999","curso":"Engenharia","email":"demo@uni.edu","situacao":"ATIVO"}'
```

### Realizar empréstimo
```bash
curl -X POST http://127.0.0.1:8080/api/emprestimos \
  -H 'Content-Type: application/json' \
  -d '{"alunoId":1,"livroId":1}'
```

### Indicadores
```bash
curl http://127.0.0.1:8080/api/indicadores
```

## Estrutura do projeto
```text
src/main/java/br/edu/faculdade/biblioquality/
  config/
  controller/
  dto/
  exception/
  model/
  repository/
  service/
src/main/resources/
  application.properties
  application-local.properties
  schema.sql
  data.sql
src/test/java/br/edu/faculdade/biblioquality/
```

## Arquitetura em camadas
- controller: recebe requests e devolve respostas HTTP
- service: concentra regras de negócio
- repository: acessa o banco com JDBC
- model: representa entidades
- dto: representa entradas e saídas
- exception: centraliza o tratamento de erros

## Catálogo de defeitos
| ID | Categoria | Tipo | Arquivo | Método | Impacto potencial | Dificuldade |
|---|---|---|---|---|---|---|
| DEF-REL-01 | Confiabilidade | Catch vazio | service/BibliotecaService.java | registrarDevolucao | Falha silenciosa | Baixa |
| DEF-REL-02 | Confiabilidade | Exceção sem log | service/BibliotecaService.java | realizarEmprestimo | Dificulta diagnóstico | Baixa |
| DEF-REL-03 | Confiabilidade | NullPointerException | service/BibliotecaService.java | atualizarLivro | Falha em fluxo com objeto nulo | Média |
| DEF-REL-04 | Confiabilidade | NullPointerException | service/BibliotecaService.java | registrarDevolucao | Falha em fluxo parcial | Média |
| DEF-REL-05 | Confiabilidade | NullPointerException | service/BibliotecaService.java | gerarIndicadores | Falha em dados incompletos | Média |
| DEF-REL-06 | Confiabilidade | Fuga de recursos | repository/LivroRepository.java | search | Vazamento de Statement | Média |
| DEF-REL-07 | Confiabilidade | Fuga de recursos | service/BibliotecaService.java | gerarTokenDemo | Vazamento de recurso de arquivo temporário | Média |
| DEF-SEC-01 | Segurança | SQL Injection | repository/LivroRepository.java | search | Pesquisa maliciosa possível | Média |
| DEF-SEC-02 | Segurança | Credenciais hardcoded | controller/EmprestimoController.java | demo | Exposição de valores fictícios | Baixa |
| DEF-SEC-03 | Segurança | Hash inseguro | service/BibliotecaService.java | gerarHashDemo | MD5 em senha fictícia | Média |
| DEF-SEC-04 | Segurança | Token inseguro | service/BibliotecaService.java | gerarTokenDemo | Token previsível | Média |
| DEF-SEC-05 | Segurança | Cookie inseguro | controller/EmprestimoController.java | demo | Exposição em navegador | Média |
| DEF-SEC-06 | Segurança | CORS permissivo | controller/EmprestimoController.java | demo | Acesso indevido local | Média |
| DEF-SEC-07 | Segurança | Log sensível | service/BibliotecaService.java | enviarNotificacaoSimulada | Informação exposta | Baixa |
| DEF-MAN-01 | Manutenibilidade | Código duplicado | controller/LivroController.java | criar/listar | Validação repetida | Baixa |
| DEF-MAN-02 | Manutenibilidade | Cálculo duplicado | service/BibliotecaService.java | calcularMulta | Regras repetidas | Média |
| DEF-MAN-03 | Manutenibilidade | Montagem repetida | service/BibliotecaService.java | gerarRelatorio | Estrutura repetitiva | Baixa |
| DEF-MAN-04 | Manutenibilidade | Alta complexidade | service/BibliotecaService.java | calcularMulta | Muitos ramos | Alta |
| DEF-MAN-05 | Manutenibilidade | Alta complexidade | service/BibliotecaService.java | realizarEmprestimo | Muitos ramos | Alta |
| DEF-MAN-06 | Manutenibilidade | God Class | service/BibliotecaService.java | classe | Responsabilidades excessivas | Alta |
| DEF-MAN-07 | Manutenibilidade | Muitos parâmetros | service/BibliotecaService.java | enviarNotificacaoSimulada | Assinatura confusa | Baixa |
| DEF-MAN-08 | Manutenibilidade | Números mágicos | service/BibliotecaService.java | calcularMulta | Valores dispersos | Baixa |
| DEF-MAN-09 | Manutenibilidade | Método longo | service/BibliotecaService.java | realizarEmprestimo | Muito extenso | Média |
| DEF-MAN-10 | Manutenibilidade | Código morto | service/BibliotecaService.java | gerarTokenDemo | Método sem uso real | Baixa |
| DEF-MAN-11 | Manutenibilidade | Parâmetro não usado | service/BibliotecaService.java | enviarNotificacaoSimulada | tipo não usado | Baixa |
| DEF-MAN-12 | Manutenibilidade | Variável pouco descritiva | service/BibliotecaService.java | gerarRelatorio | uso de variáveis genéricas | Baixa |
| DEF-MAN-13 | Manutenibilidade | Retorno complexo | service/BibliotecaService.java | gerarRelatorio | Estrutura de dados overcomplicada | Baixa |

<details>
<summary>Gabarito orientativo para o professor</summary>

Conteúdo orientativo para análise em sala, com foco nos defeitos e nas métricas de qualidade.
</details>
