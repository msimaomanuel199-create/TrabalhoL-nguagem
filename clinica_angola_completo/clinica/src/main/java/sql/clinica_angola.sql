-- ============================================================
--  SISTEMA DE GESTÃO DE CLÍNICA MÉDICA — ANGOLA
--  Universidade Kimpa Vita | Engenharia Informática
-- ============================================================

CREATE DATABASE IF NOT EXISTS clinica_angola
    CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE clinica_angola;

CREATE TABLE IF NOT EXISTS usuarios (
    id        INT PRIMARY KEY AUTO_INCREMENT,
    nome      VARCHAR(150) NOT NULL,
    username  VARCHAR(50) NOT NULL UNIQUE,
    senha     VARCHAR(255) NOT NULL,
    perfil    ENUM('ADMIN','MEDICO','RECEPCAO') NOT NULL,
    ativo     BOOLEAN NOT NULL DEFAULT TRUE,
    criado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS pacientes (
    id               INT PRIMARY KEY AUTO_INCREMENT,
    nome             VARCHAR(150) NOT NULL,
    bi               VARCHAR(20) UNIQUE,
    data_nascimento  DATE,
    sexo             ENUM('M','F') NOT NULL,
    telefone         VARCHAR(20),
    email            VARCHAR(100),
    provincia        VARCHAR(50),
    municipio        VARCHAR(80),
    bairro           VARCHAR(100),
    endereco         VARCHAR(255),
    tipo_sanguineo   ENUM('A+','A-','B+','B-','AB+','AB-','O+','O-'),
    historico_medico TEXT,
    alergias         TEXT,
    ativo            BOOLEAN NOT NULL DEFAULT TRUE,
    criado_em        DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS medicos (
    id            INT PRIMARY KEY AUTO_INCREMENT,
    nome          VARCHAR(150) NOT NULL,
    numero_om     VARCHAR(20) NOT NULL UNIQUE,
    especialidade VARCHAR(100) NOT NULL,
    telefone      VARCHAR(20),
    email         VARCHAR(100),
    provincia     VARCHAR(50),
    ativo         BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS consultas (
    id          INT PRIMARY KEY AUTO_INCREMENT,
    paciente_id INT NOT NULL,
    medico_id   INT NOT NULL,
    data_hora   DATETIME NOT NULL,
    motivo      VARCHAR(255),
    status      ENUM('AGENDADA','CONFIRMADA','REALIZADA','CANCELADA') NOT NULL DEFAULT 'AGENDADA',
    valor_kz    DECIMAL(10,2),
    observacoes VARCHAR(255),
    criado_em   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_c_pac FOREIGN KEY (paciente_id) REFERENCES pacientes(id),
    CONSTRAINT fk_c_med FOREIGN KEY (medico_id)   REFERENCES medicos(id)
);

CREATE TABLE IF NOT EXISTS prontuarios (
    id          INT PRIMARY KEY AUTO_INCREMENT,
    consulta_id INT NOT NULL UNIQUE,
    diagnostico TEXT,
    prescricao  TEXT,
    observacoes TEXT,
    criado_em   DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_p_con FOREIGN KEY (consulta_id) REFERENCES consultas(id)
);

-- Dados iniciais — senha padrão: admin123
INSERT INTO usuarios (nome, username, senha, perfil) VALUES
('Administrador', 'admin', '00000', 'ADMIN'),
('Dr. António Mbemba', 'dr.mbemba', 'a665a45920422f9d417e4867efdc4fb8a04a1f3fff1fa07e998e86f7f7a27ae3', 'MEDICO'),
('Maria da Conceição', 'recepcao1', 'a665a45920422f9d417e4867efdc4fb8a04a1f3fff1fa07e998e86f7f7a27ae3', 'RECEPCAO');

INSERT INTO medicos (nome, numero_om, especialidade, telefone, provincia) VALUES
('Dr. António Mbemba',      'OM-00123', 'Clínica Geral', '+244 923 111 222', 'Luanda'),
('Dra. Esperança Kiala',    'OM-00456', 'Pediatria',     '+244 912 333 444', 'Luanda'),
('Dr. José Mateus Lukamba', 'OM-00789', 'Cardiologia',   '+244 933 555 666', 'Benguela');

INSERT INTO pacientes (nome, bi, data_nascimento, sexo, telefone, provincia, municipio, bairro, tipo_sanguineo) VALUES
('Ana Filomena Teixeira', '003456789LA041', '1990-05-14', 'F', '+244 921 000 111', 'Luanda',  'Talatona', 'Camama',     'O+'),
('Carlos Domingos Neto',  '007891234LA042', '1985-11-30', 'M', '+244 932 000 222', 'Luanda',  'Viana',    'Km 30',      'A+'),
('Beatriz Lopes Pinto',   '001234567HU041', '2001-03-08', 'F', '+244 912 000 333', 'Huambo',  'Huambo',   'Bela Vista', 'B+');

INSERT INTO consultas (paciente_id, medico_id, data_hora, motivo, status, valor_kz) VALUES
(1, 1, '2026-06-15 08:00:00', 'Consulta de rotina', 'AGENDADA',  5000.00),
(2, 3, '2026-06-15 09:30:00', 'Dor no peito',       'CONFIRMADA',8000.00),
(3, 2, '2026-06-16 10:00:00', 'Febre e tosse',      'AGENDADA',  5000.00);
