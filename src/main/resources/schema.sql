CREATE TABLE livros (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    autor VARCHAR(255) NOT NULL,
    isbn VARCHAR(100) NOT NULL,
    categoria VARCHAR(100) NOT NULL,
    quantidade_disponivel INT NOT NULL,
    situacao VARCHAR(50) NOT NULL
);

CREATE TABLE alunos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    matricula VARCHAR(100) NOT NULL,
    curso VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    situacao VARCHAR(50) NOT NULL
);

CREATE TABLE emprestimos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    aluno_id BIGINT NOT NULL,
    livro_id BIGINT NOT NULL,
    data_emprestimo DATE NOT NULL,
    data_prevista_devolucao DATE NOT NULL,
    data_devolucao DATE,
    valor_multa DECIMAL(10,2) DEFAULT 0,
    situacao VARCHAR(50) NOT NULL
);
