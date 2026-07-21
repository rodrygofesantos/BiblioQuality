INSERT INTO livros (titulo, autor, isbn, categoria, quantidade_disponivel, situacao) VALUES
('Dom Casmurro', 'Machado de Assis', '978-85-359-0277-5', 'Literatura', 3, 'DISPONIVEL'),
('A Hora da Estrela', 'Clarice Lispector', '978-85-359-0278-2', 'Literatura', 2, 'DISPONIVEL'),
('O Pequeno Príncipe', 'Antoine de Saint-Exupéry', '978-85-359-0279-9', 'Infantil', 4, 'DISPONIVEL'),
('1984', 'George Orwell', '978-85-359-0280-6', 'Ficção', 2, 'DISPONIVEL'),
('A Arte da Guerra', 'Sun Tzu', '978-85-359-0281-3', 'Estratégia', 1, 'DISPONIVEL'),
('Fundamentos de Java', 'Herbert Schildt', '978-85-359-0282-0', 'Didático', 5, 'DISPONIVEL'),
('Clean Code', 'Robert C. Martin', '978-85-359-0283-7', 'Didático', 3, 'DISPONIVEL'),
('Engenharia de Software', 'Ian Sommerville', '978-85-359-0284-4', 'Didático', 2, 'DISPONIVEL'),
('Sapiens', 'Yuval Noah Harari', '978-85-359-0285-1', 'História', 2, 'DISPONIVEL'),
('O Poder do Hábito', 'Charles Duhigg', '978-85-359-0286-8', 'Psicologia', 2, 'DISPONIVEL'),
('Introdução à Álgebra', 'Daniel A. Marcus', '978-85-359-0287-5', 'Didático', 1, 'DISPONIVEL'),
('O Mundo de Sofia', 'Jostein Gaarder', '978-85-359-0288-2', 'Filosofia', 2, 'DISPONIVEL'),
('A Metamorfose', 'Franz Kafka', '978-85-359-0289-9', 'Literatura', 1, 'DISPONIVEL'),
('Design Patterns', 'Erich Gamma', '978-85-359-0290-6', 'Didático', 2, 'DISPONIVEL'),
('O Codificador Limpo', 'Robert C. Martin', '978-85-359-0291-3', 'Didático', 3, 'DISPONIVEL');

INSERT INTO alunos (nome, matricula, curso, email, situacao) VALUES
('Ana Paula', '202401001', 'Engenharia de Software', 'ana@uni.edu', 'ATIVO'),
('Bruno Costa', '202401002', 'Administração', 'bruno@uni.edu', 'ATIVO'),
('Carla Mendes', '202401003', 'Direito', 'carla@uni.edu', 'ATIVO'),
('Diego Santos', '202401004', 'Engenharia Civil', 'diego@uni.edu', 'ATIVO'),
('Elisa Rocha', '202401005', 'Medicina', 'elisa@uni.edu', 'ATIVO'),
('Felipe Lima', '202401006', 'Engenharia de Software', 'felipe@uni.edu', 'ATIVO'),
('Gabriela Nunes', '202401007', 'Biologia', 'gabriela@uni.edu', 'ATIVO'),
('Henrique Torres', '202401008', 'Arquitetura', 'henrique@uni.edu', 'ATIVO'),
('Isabela Cruz', '202401009', 'Psicologia', 'isabela@uni.edu', 'ATIVO'),
('João Pereira', '202401010', 'Engenharia de Software', 'joao@uni.edu', 'ATIVO');

INSERT INTO emprestimos (aluno_id, livro_id, data_emprestimo, data_prevista_devolucao, data_devolucao, valor_multa, situacao) VALUES
(1, 1, '2026-06-01', '2026-06-08', '2026-06-09', 3.00, 'DEVOLVIDO'),
(2, 2, '2026-06-10', '2026-06-17', NULL, 0.00, 'ATIVO'),
(3, 6, '2026-06-12', '2026-06-19', NULL, 0.00, 'ATIVO'),
(4, 7, '2026-05-20', '2026-05-27', '2026-05-30', 6.00, 'DEVOLVIDO'),
(5, 8, '2026-06-15', '2026-06-22', NULL, 0.00, 'ATIVO');
