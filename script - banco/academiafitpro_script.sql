CREATE DATABASE academiafitpro;
USE academiafitpro;

CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100),
    senha VARCHAR(100),
    peso DOUBLE,
    altura DOUBLE,
    dias_treino INT,
    meta VARCHAR(100)
);


CREATE TABLE treinos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    tipo VARCHAR(50),
    observacoes TEXT,
    data_inicio DATE,
    id_usuario INT,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id) ON DELETE CASCADE
);
CREATE TABLE exercicios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    grupo_muscular VARCHAR(50),
    series INT,
    repeticoes INT,
    carga DOUBLE,
    id_treino INT,
    FOREIGN KEY (id_treino) REFERENCES treinos(id) ON DELETE CASCADE
);

CREATE TABLE avaliacoes (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT,
    peso DOUBLE,
    altura DOUBLE,
    percentual_gordura DOUBLE,
    data_avaliacao DATE,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id) ON DELETE CASCADE
);

