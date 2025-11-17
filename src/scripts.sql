
CREATE TABLE Leitor (
cpf VARCHAR(11) PRIMARY KEY,
nome VARCHAR(255) NOT NULL,
endereco VARCHAR(255),
telefone VARCHAR(15),
email VARCHAR(100)
);

CREATE TABLE Livro (
isbn VARCHAR(13) PRIMARY KEY,
titulo VARCHAR(255) NOT NULL,
autor VARCHAR(255),
editora VARCHAR(100),
anoPublicacao INT
);

CREATE TABLE Emprestimo (
idEmprestimo VARCHAR(255) PRIMARY KEY,
idLivroIsbn VARCHAR(13) NOT NULL,
idLeitorCpf VARCHAR(11) NOT NULL,
dataEmprestimo VARCHAR(10),
dataDevolucao VARCHAR(10),
FOREIGN KEY (idLivroIsbn) REFERENCES Livro(isbn) ON DELETE CASCADE,
FOREIGN KEY (idLeitorCpf) REFERENCES Leitor(cpf) ON DELETE CASCADE
);

-- Inserção de dados de exemplo para teste
INSERT INTO Leitor (cpf, nome, endereco, telefone, email) VALUES
('11122233344', 'João da Silva', 'Rua A, 123', '11987654321', 'joao.silva@email.com'),
('55566677788', 'Maria Oliveira', 'Av. B, 456', '21912345678', 'maria.oliveira@email.com');

INSERT INTO Livro (isbn, titulo, autor, editora, anoPublicacao) VALUES
('9788533302273', 'O Senhor dos Anéis', 'J.R.R. Tolkien', 'HarperCollins', 2019),
('9788576573138', '1984', 'George Orwell', 'Companhia das Letras', 2015);