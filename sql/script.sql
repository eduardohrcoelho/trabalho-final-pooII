CREATE DATABASE IF NOT EXISTS agenda_compromissos
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE USER IF NOT EXISTS 'agenda'@'localhost' IDENTIFIED BY 'agenda123';
GRANT ALL PRIVILEGES ON agenda_compromissos.* TO 'agenda'@'localhost';
FLUSH PRIVILEGES;

USE agenda_compromissos;

CREATE TABLE IF NOT EXISTS compromisso (
    codigo INT AUTO_INCREMENT PRIMARY KEY,
    descricao VARCHAR(200) NOT NULL,
    data_compromisso DATE NOT NULL,
    horario TIME NOT NULL,
    nome_contato VARCHAR(100) NOT NULL,
    telefone VARCHAR(20)  NOT NULL,
    situacao ENUM('PENDENTE','CONCLUIDO') NOT NULL DEFAULT 'PENDENTE'
);