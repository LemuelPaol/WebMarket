USE webmarket;

DELETE FROM amministratore;
DELETE FROM tecnico;
DELETE FROM ordinante;
DELETE FROM proposta;
DELETE FROM categoria;
DELETE FROM caratteristica;
DELETE FROM richiesta;
DELETE FROM composta;


-- Amministratori.
INSERT INTO `amministratore` (ID, email, username, `password`)
VALUES (1, 'admin@webmarket.it', 'admin', '813473e507de2e9211446e036e2f2ba4c81a9ea3bd84c2258751a2b3c33b602c0eddc2e1663ecea219049f8ec07a7167'); -- Password: admin


-- Tecnici.
INSERT INTO `tecnico` (ID, email, username, `password`)
VALUES (1, 'tecnico1@webmarket.it', 'tec1', '36fe371ba4a01186704a95cc8ae6f429fd2bc6e72bdd07a4933b6018dfcdfcdd4b584e59d4cbc12d15d0cd7800be7d9c'); -- Password: tec1

INSERT INTO `tecnico` (ID, email, username, `password`)
VALUES (2, 'tecnico2@webmarket.it', 'tec2', 'f38ac1f94dc7114d4d343d40682fad90b2c74b03834fc0260c5cc02292769d726d4196bdd6969c0477fe496ab7a3a11a'); -- Password: tec2

INSERT INTO `tecnico` (ID, email, username, `password`)
VALUES (3, 'tecnico3@webmarket.it', 'tec3', 'fa9c37e9d9db5f4e78eb35a52bb2afe63f1b14daa5430d7d492fdf4bae301ec70582aa98137e496ddc01dc55c9c48864'); -- Password: tec3


-- Ordinanti.
INSERT INTO `ordinante` (ID, email, username, `password`)
VALUES (1, 'therealdaviderossi@icloud.com', 'therealdaviderossi', 'dbd16c3ef9dbbd5b227fc4ba7c5bc319c3497e06fc269948f84b9a663a794ec128f07577530fe5b333d407fe48e1d024'); -- Password: DavideRossi

INSERT INTO `ordinante` (ID, email, username, `password`)
VALUES (2, 'lemuel.paolini@gmail.com', 'LemuelPaol', '237a02f35f720da279bf022eb1db2df37929a38f669643b8636ff642741c758fff5b711a15945076b53a5a58398cb3bc'); -- Password: LemuelPaolini


-- Proposte di acquisto.
INSERT INTO `proposta` (ID, codice_prodotto, nome_produttore, nome_prodotto, prezzo, url, note)
VALUES (1, 8001234567890, 'De Cecco', 'Passata di Pomodoro classica da 700g', 1.59, 'https://www.amazon.it/Cecco-Passata-Pomodoro-Classica-Vellutata/dp/B00PHJZM66/ref=sr_1_5?crid=KDHL8E03BIF7&dib=eyJ2IjoiMSJ9.KMFBoadKtsSj1EFJ5EA7PFb9NgFvuucssHbv9o7PUhFQ4taQfgtISjvNAFUOcg9QUEm6W6XyO2C6dq1cOVfp3cKwaG-sTHuWAmQaynqcZ9MK_mn7R08-__A6v-BTOggT_tGKgi-_p8WGi6xkqslVlT23Z2p2FJ5i8HPrGFuDUfzWtVR9gcWabeNf_OseAWvFf4z1sa901U1gy7wHgPlbqfgUcObZuwVtYdx0FdhC90wZI3veaZwVrb7rPWXMuP83Cst36vmJ4drk-VaJewCv8r4QCLNXuYDHFzJUKlgBhdI.1AQZHONpsD0vP4vtqJuWPrij7fVWlvg11Aea0pyuLA4&dib_tag=se&keywords=passata+di+pomodoro&qid=1724148433&sprefix=passata+di+%2Caps%2C101&sr=8-5', NULL);

INSERT INTO `proposta` (ID, codice_prodotto, nome_produttore, nome_prodotto, prezzo, url, note, stato)
VALUES (2, 8011234567890, 'Heinz', 'Maionese al tartufo da 240 g', 3.49, 'https://www.amazon.it/Heinz-Maionese-tartufo-sapore-insalate/dp/B08BCTVK36/ref=sr_1_2?crid=1YO60EFIG7DH&dib=eyJ2IjoiMSJ9.FZXKWl1Yh5rl6y2KwQq1fI2zF6gPYzy_-C7J4uIzrXAUU6okOZ5hFRLDU5sPcZwBQMi_qFIwjgJt0Tc8QpnYInfgLLqMX13Q0ZPCC04HMZF682UqdMVTrC9S82V3CkLcmJe0-IOYOV5IjACRO4mbTCYg4CxTrqLKria1Phw8W_aJn_om6WBXZ_6R0nYJe7EglCBM3SLAMKejvL9Xafu6y7JdC7kolYvI_rTjvWEA8q_kh43chQV7oCHCgg-sUfsYO2ttdf656aZ7usgVEhzRf6iBsW6b-fjngD-ratZaOAI.GVe8RrkyKyrEza9BpOgJ0fdDToxjNIPZ5roCR-48QHI&dib_tag=se&keywords=salsa+heinz+maionese+al+tartufo&qid=1724148694&sprefix=heinz+salsa+maio%2Caps%2C107&sr=8-2', 'Il prodotto contiene frutta secca.', 'Proposta rifiutata (prodotto non conforme)');

INSERT INTO `proposta` (ID, codice_prodotto, nome_produttore, nome_prodotto, prezzo, url, note, stato)
VALUES (3, 8021234567890, 'Kemeco', 'Detersivo igienizzante per pavimenti da 1.25l', 1.49, 'https://www.amazon.it/Rio-Casamia-Detersivo-Igienizzante-1-25/dp/B00J0JIASG/ref=sr_1_1?crid=3KJQQX0BGAN20&dib=eyJ2IjoiMSJ9.Wn-1BlvJWckJ8YRdpcsoU4RgfxdJiKGmPKPNAkou-zwaz9a_jFmWCbRxosUWrLTcqGMPiMPWNl8bsB4dCuu3mqKgZOp_9H9Zn8eg_PGiLVGo0zsfj_6qjyRvq2nO2rQcH_09RRzScXrrsoJbhOm9GDoeSKB5fmZwSBDcEWnDrzEWy46N7JGvF8C78MZ-eWTkFzSJL27ItuwUUAXoktigOfhJNJIyJxHVX49eEY7VApTYepjwwF8cvJ6BcKYIi_kQOCsvyGa0nEHrANdwpiEuIYXWiyDABPCCGGggfXBdrDY.zVk3A2LO5wVGBAjpi0begHr6UJR1tA5T8o99kk6YPGI&dib_tag=se&keywords=rio+casa+mia&qid=1724148946&sprefix=rio+casa%2Caps%2C108&sr=8-1', NULL, 'Proposta accettata');


-- Categorie.
INSERT INTO `categoria` (ID, nome)
VALUES (1, 'Alimentari');

INSERT INTO `categoria` (ID, nome)
VALUES (2, 'Casalinghi');


-- Caratteristiche.
INSERT INTO `caratteristica` (ID, nome, ID_categoria)
VALUES (1, 'Marca alimento', 1);

INSERT INTO `caratteristica` (ID, nome, ID_categoria)
VALUES (2, 'Data di scadenza', 1);

INSERT INTO `caratteristica` (ID, nome, ID_categoria)
VALUES (3, 'Tipo di conservazione', 1);

INSERT INTO `caratteristica` (ID, nome, ID_categoria)
VALUES (4, 'Peso alimento', 1);

INSERT INTO `caratteristica` (ID, nome, ID_categoria)
VALUES (5, 'Grassi', 1);

INSERT INTO `caratteristica` (ID, nome, ID_categoria)
VALUES (6, 'Paese di origine', 1);

INSERT INTO `caratteristica` (ID, nome, ID_categoria)
VALUES (7, 'Marca casalingo', 2);

INSERT INTO `caratteristica` (ID, nome, ID_categoria)
VALUES (8, 'Tipo di materiale', 2);

INSERT INTO `caratteristica` (ID, nome, ID_categoria)
VALUES (9, 'Peso casalingo', 2);

INSERT INTO `caratteristica` (ID, nome, ID_categoria)
VALUES (10, 'Dimensione casalingo', 2);


-- Richieste di acquisto.
INSERT INTO `richiesta` (ID, data_ora, ID_tecnico, ID_proposta, ID_ordinante, ID_categoria)
VALUES (1, '2024-05-23 20:49:00', NULL, NULL, 1, 1);

INSERT INTO `richiesta` (ID, data_ora, stato, ID_tecnico, ID_proposta, ID_ordinante, ID_categoria)
VALUES (2, '2024-06-01 13:27:00', 'In attesa di risposta', 2, NULL, 1, 2);

INSERT INTO `richiesta` (ID, data_ora, stato, ID_tecnico, ID_proposta, ID_ordinante, ID_categoria)
VALUES (3, '2024-06-01 14:10:00', 'Ordinato', 1, 3, 2, 2);

INSERT INTO `richiesta` (ID, data_ora, stato, ID_tecnico, ID_proposta, ID_ordinante, ID_categoria)
VALUES (4, '2024-06-02 16:19:00', 'Proposta ricevuta', 3, 1, 2, 1);

INSERT INTO `richiesta` (ID, data_ora, stato, note, ID_tecnico, ID_proposta, ID_ordinante, ID_categoria)
VALUES (5, '2024-07-15 23:57:00', 'In attesa di risposta', 'Preferisco la confezione da 10.', 1, 2, 1, 1);


-- Composta.
INSERT INTO `composta` (ID_richiesta, ID_caratteristica, valore)
VALUES (1, 1, 'Divella'),
	   (1, 2, 'Lunga scadenza'),
       (1, 3, 'Lunga conservazione'),
       (1, 4, 'Meno di 10 kg'),
       (1, 5, '20 g'),
       (1, 6, 'Italia');

INSERT INTO `composta` (ID_richiesta, ID_caratteristica, valore)
VALUES (2, 7, 'Vileda'),
	   (2, 8, 'Plastica'),
       (2, 9, '2 kg'),
       (2, 10, '45 x 33 x 32 cm');

INSERT INTO `composta` (ID_richiesta, ID_caratteristica, valore)
VALUES (3, 7, 'Rio'),
	   (3, 8, 'Plastica'),
       (3, 9, '1.5 kg'),
       (3, 10, '6.4 x 11.8 x 30.9 cm');

INSERT INTO `composta` (ID_richiesta, ID_caratteristica, valore)
VALUES (4, 1, 'De Cecco'),
	   (4, 2, 'Media scadenza'),
       (4, 3, 'Lunga conservazione'),
       (4, 4, 'Meno di 1 kg'),
       (4, 5, '0.1 g'),
       (4, 6, 'Italia');

INSERT INTO `composta` (ID_richiesta, ID_caratteristica, valore)
VALUES (5, 1, 'Heinz');

INSERT INTO `composta` (ID_richiesta, ID_caratteristica)
VALUES (5, 2), (5, 3), (5, 4), (5, 5), (5, 6);