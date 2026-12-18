-- Base de donnees du projet Bibliotheque
-- Une table par classe Java : exemplaire, adherent, emprunt
-- Les associations deviennent des cles etrangeres dans la table emprunt

CREATE DATABASE IF NOT EXISTS bibliotheque;
USE bibliotheque;

DROP TABLE IF EXISTS emprunt;
DROP TABLE IF EXISTS exemplaire;
DROP TABLE IF EXISTS adherent;

CREATE TABLE exemplaire (
    id_exemplaire VARCHAR(20) PRIMARY KEY
);

CREATE TABLE adherent (
    id_adherent VARCHAR(50) PRIMARY KEY,
    email       VARCHAR(100)
);

-- Exemplaire 1 --- 0..n Emprunt
-- Adherent   1 --- 0..n Emprunt (effectue)
CREATE TABLE emprunt (
    id_emprunt    INT AUTO_INCREMENT PRIMARY KEY,
    date_debut    INT NOT NULL,
    date_retour   INT NOT NULL,
    id_exemplaire VARCHAR(20) NOT NULL,
    id_adherent   VARCHAR(50) NOT NULL,
    FOREIGN KEY (id_exemplaire) REFERENCES exemplaire(id_exemplaire),
    FOREIGN KEY (id_adherent)   REFERENCES adherent(id_adherent)
);

-- Donnees d'exemple
INSERT INTO exemplaire (id_exemplaire) VALUES ('EX-1');
INSERT INTO exemplaire (id_exemplaire) VALUES ('EX-2');
INSERT INTO exemplaire (id_exemplaire) VALUES ('EX-3');

INSERT INTO adherent (id_adherent, email) VALUES ('Alice', 'alice@mail.com');
INSERT INTO adherent (id_adherent, email) VALUES ('Bob', 'bob@mail.com');

INSERT INTO emprunt (date_debut, date_retour, id_exemplaire, id_adherent) VALUES (1, 21, 'EX-1', 'Alice');
INSERT INTO emprunt (date_debut, date_retour, id_exemplaire, id_adherent) VALUES (5, 25, 'EX-2', 'Alice');
INSERT INTO emprunt (date_debut, date_retour, id_exemplaire, id_adherent) VALUES (10, 30, 'EX-3', 'Bob');

-- Requetes utiles

-- 1. Les emprunts d'un adherent
SELECT * FROM emprunt WHERE id_adherent = 'Alice';

-- 2. Les jours de retard au jour 25 (comme joursDeRetard(25) en Java)
SELECT id_emprunt, id_adherent, id_exemplaire, 25 - date_retour AS jours_de_retard
FROM emprunt
WHERE date_retour < 25;

-- 3. Les adherents les plus actifs
SELECT id_adherent, COUNT(*) AS nb_emprunts
FROM emprunt
GROUP BY id_adherent
ORDER BY nb_emprunts DESC;
