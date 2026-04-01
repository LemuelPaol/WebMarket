DROP DATABASE IF EXISTS webmarket;


CREATE DATABASE webmarket;
USE webmarket;


DROP USER IF EXISTS 'admin'@'localhost';
CREATE USER 'admin'@'localhost' IDENTIFIED BY 'admin';
GRANT SELECT,INSERT,UPDATE,DELETE,EXECUTE ON webmarket.* TO 'admin'@'localhost';


CREATE TABLE amministratore (
    ID INTEGER UNSIGNED PRIMARY KEY AUTO_INCREMENT,
    email VARCHAR(100) NOT NULL UNIQUE,
    username VARCHAR(100) NOT NULL UNIQUE,
    `password` VARCHAR(100) NOT NULL,
    `version` BIGINT UNSIGNED NOT NULL DEFAULT 1
);


CREATE TABLE tecnico (
    ID INTEGER UNSIGNED PRIMARY KEY AUTO_INCREMENT,
    email VARCHAR(100) NOT NULL UNIQUE,
    username VARCHAR(100) NOT NULL UNIQUE,
    `password` VARCHAR(100) NOT NULL,
    `version` BIGINT UNSIGNED NOT NULL DEFAULT 1
);


CREATE TABLE ordinante (
    ID INTEGER UNSIGNED PRIMARY KEY AUTO_INCREMENT,
    email VARCHAR(100) NOT NULL UNIQUE,
    username VARCHAR(100) NOT NULL UNIQUE,
    `password` VARCHAR(100) NOT NULL,
    `version` BIGINT UNSIGNED NOT NULL DEFAULT 1
);


CREATE TABLE proposta (
    ID INTEGER UNSIGNED PRIMARY KEY AUTO_INCREMENT,
    codice_prodotto BIGINT UNSIGNED NOT NULL,
    nome_produttore VARCHAR(100) NOT NULL,
    nome_prodotto VARCHAR(100) NOT NULL,
    prezzo DOUBLE NOT NULL,
    url VARCHAR(1000),
    note VARCHAR(1000),
    stato ENUM('Proposta accettata', 'Proposta rifiutata (prodotto non conforme)', 'Proposta rifiutata (prodotto non desiderato)', 'Proposta rifiutata (prodotto costoso)', 'In attesa di conferma') NOT NULL DEFAULT 'In attesa di conferma',
    `version` BIGINT UNSIGNED NOT NULL DEFAULT 1
);


CREATE TABLE categoria (
    ID INTEGER UNSIGNED PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL UNIQUE,
    `version` BIGINT UNSIGNED NOT NULL DEFAULT 1
);


CREATE TABLE caratteristica (
    ID INTEGER UNSIGNED PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL UNIQUE,
    ID_categoria INTEGER UNSIGNED NOT NULL,
    `version` BIGINT UNSIGNED NOT NULL DEFAULT 1,
    CONSTRAINT caratteristica_categoria FOREIGN KEY (ID_categoria)
        REFERENCES categoria (ID)
        ON DELETE CASCADE ON UPDATE CASCADE
);


CREATE TABLE richiesta (
    ID INTEGER UNSIGNED PRIMARY KEY AUTO_INCREMENT,
    data_ora TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    stato ENUM('Non assegnata', 'In attesa di risposta', 'Proposta ricevuta', 'Ordinato', 'Accettata', 'Rifiutata (prodotto non conforme)', 'Rifiutata (prodotto danneggiato)', 'Rifiutata (scatola aperta)') NOT NULL DEFAULT 'Non assegnata',
    note VARCHAR(1000),
    ID_tecnico INTEGER UNSIGNED,
    ID_proposta INTEGER UNSIGNED,
    ID_ordinante INTEGER UNSIGNED NOT NULL,
    ID_categoria INTEGER UNSIGNED NOT NULL,
    CONSTRAINT richiesta_tecnico FOREIGN KEY (ID_tecnico)
        REFERENCES tecnico (ID)
        ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT richiesta_proposta FOREIGN KEY (ID_proposta)
        REFERENCES proposta (ID)
        ON DELETE RESTRICT ON UPDATE CASCADE,
    CONSTRAINT richiesta_ordinante FOREIGN KEY (ID_ordinante)
        REFERENCES ordinante (ID)
        ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT richiesta_categoria FOREIGN KEY (ID_categoria)
        REFERENCES categoria (ID)
        ON DELETE RESTRICT ON UPDATE CASCADE,
    `version` BIGINT UNSIGNED NOT NULL DEFAULT 1
);


CREATE TABLE composta (
    ID_richiesta INTEGER UNSIGNED NOT NULL,
    ID_caratteristica INTEGER UNSIGNED NOT NULL,
    valore VARCHAR(100) DEFAULT 'Indifferente',
    `version` BIGINT UNSIGNED NOT NULL DEFAULT 1,
    CONSTRAINT composta_richiesta FOREIGN KEY (ID_richiesta)
        REFERENCES richiesta (ID)
        ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT composta_caratteristica FOREIGN KEY (ID_caratteristica)
        REFERENCES caratteristica (ID)
        ON DELETE CASCADE ON UPDATE CASCADE,
    PRIMARY KEY (ID_richiesta , ID_caratteristica)
);