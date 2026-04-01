package com.ifantastici2.webmarket.data.DAO.impl;

import com.ifantastici2.webmarket.data.DAO.PropostaDAO;
import com.ifantastici2.webmarket.data.model.Proposta;
import com.ifantastici2.webmarket.data.model.StatoProposta;
import com.ifantastici2.webmarket.data.model.impl.proxy.PropostaProxy;
import com.ifantastici2.webmarket.framework.data.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class PropostaDAO_MySQL extends DAO implements PropostaDAO {
    private PreparedStatement iProposta;
    private PreparedStatement uProposta;
    private PreparedStatement sPropostaByID;

    public PropostaDAO_MySQL(DataLayer d) {
        super(d);
    }

    @Override
    public void init() throws DataException {
        try {
            super.init();

            iProposta = connection.prepareStatement("INSERT INTO proposta (codice_prodotto, nome_produttore, nome_prodotto, prezzo, url, note) VALUES (?,?,?,?,?,?)", Statement.RETURN_GENERATED_KEYS);
            uProposta = connection.prepareStatement("UPDATE proposta SET stato = ?, version = ? WHERE ID = ? AND version = ?");
            sPropostaByID = connection.prepareStatement("SELECT * FROM proposta WHERE ID = ?");
        } catch (SQLException e) {
            throw new DataException("Error initializing webmarket data layer", e);
        }
    }

    @Override
    public void destroy() throws DataException {
        try {
            iProposta.close();
            uProposta.close();
            sPropostaByID.close();
        } catch (SQLException e) {
            throw new DataException("Can't destroy prepared statements", e);
        }

        super.destroy();
    }


    @Override
    public Proposta createProposta() {
        return new PropostaProxy(getDataLayer());
    }

    private PropostaProxy createProposta(ResultSet rs) throws DataException {
        try {
            PropostaProxy p = (PropostaProxy) createProposta();

            p.setKey(rs.getInt("ID"));
            p.setNomeProduttore(rs.getString("nome_produttore"));
            p.setNomeProdotto(rs.getString("nome_prodotto"));
            p.setCodiceProdotto(rs.getLong("codice_prodotto"));
            p.setPrezzo(rs.getDouble("prezzo"));
            p.setUrl(rs.getString("url"));
            p.setNote(rs.getString("note"));

            StatoProposta statoProposta = null;
            switch (rs.getString("stato")) {
                case "In attesa di conferma":
                    statoProposta = StatoProposta.IN_ATTESA;
                    break;
                case "Proposta accettata":
                    statoProposta = StatoProposta.PROPOSTA_ACCETTATA;
                    break;
                case "Proposta rifiutata (prodotto non conforme)":
                    statoProposta = StatoProposta.PROPOSTA_RIFIUTATA_NON_CONFORME;
                    break;
                case "Proposta rifiutata (prodotto non desiderato)":
                    statoProposta = StatoProposta.PROPOSTA_RIFIUTATA_NON_DESIDERATO;
                    break;
                case "Proposta rifiutata (prodotto costoso)":
                    statoProposta = StatoProposta.PROPOSTA_RIFIUTATA_COSTOSO;
                    break;
                default:
                    break;
            }
            p.setStatoProposta(statoProposta);

            p.setVersion(rs.getLong("version"));

            return p;
        } catch (SQLException e) {
            throw new DataException("Unable to create Proposta object form ResultSet", e);
        }
    }

    @Override
    public int storeProposta(Proposta proposta) throws DataException {
        /*
         * Questa variabile locale verrà utilizzata soltanto per l'inserimento (nell'aggiornamento rimarrà a 0). Nello
         * specifico, conterrà l'ID della proposta appena aggiunta.
         */
        int risultato = 0;

        try {
            if (proposta.getKey() != null && proposta.getKey() > 0) { // Update.
                // Non facciamo nulla se l'oggetto è un proxy e indica di non aver subito modifiche.
                if (proposta instanceof DataItemProxy && !((DataItemProxy) proposta).isModified()) {
                    return 0;
                }

                uProposta.setString(1, String.valueOf(proposta.getStatoProposta().getStatoProposta()));

                long current_version = proposta.getVersion();
                long next_version = current_version + 1;

                uProposta.setLong(2, next_version);
                uProposta.setInt(3, proposta.getKey());
                uProposta.setLong(4, current_version);

                if (uProposta.executeUpdate() == 0) {
                    throw new OptimisticLockException(proposta);
                } else {
                    proposta.setVersion(next_version);
                }
            } else { // Insert.
                iProposta.setLong(1, proposta.getCodiceProdotto());
                iProposta.setString(2, proposta.getNomeProduttore());
                iProposta.setString(3, proposta.getNomeProdotto());
                iProposta.setDouble(4, proposta.getPrezzo());
                iProposta.setString(5, (proposta.getUrl().length() == 0) ? null : proposta.getUrl());
                iProposta.setString(6, (proposta.getNote().length() == 0) ? null : proposta.getNote());

                if (iProposta.executeUpdate() == 1) {
                    // Per leggere la chiave generata dal database
                    // per il record appena inserito, usiamo il metodo
                    // getGeneratedKeys sullo statement.
                    try (ResultSet keys = iProposta.getGeneratedKeys()) {
                        // Il valore restituito è un ResultSet con un record
                        // per ciascuna chiave generata (uno solo nel nostro caso).
                        if (keys.next()) {
                            // I campi del record sono le componenti della chiave
                            // (nel nostro caso, un solo intero).
                            risultato = keys.getInt(1);
                            // Aggiornaimo la chiave in caso di inserimento.
                            proposta.setKey(risultato);
                            // Inseriamo il nuovo oggetto nella cache.
                            dataLayer.getCache().add(Proposta.class, proposta);
                        }
                    }
                }
            }

            // Se abbiamo un proxy, resettiamo il suo attributo dirty.
            if (proposta instanceof DataItemProxy) {
                ((DataItemProxy) proposta).setModified(false);
            }

            return risultato;
        } catch (SQLException | OptimisticLockException e) {
            throw new DataException("Unable to store proposta", e);
        }
    }

    @Override
    public Proposta getPropostaByID(int proposta_key) throws DataException {
        Proposta p = null;

        // Prima vediamo se l'oggetto è già stato caricato.
        if (dataLayer.getCache().has(Proposta.class, proposta_key)) {
            p = dataLayer.getCache().get(Proposta.class, proposta_key);
        } else {
            // Altrimenti lo carichiamo dal database.
            try {
                sPropostaByID.setInt(1, proposta_key);
                try (ResultSet rs = sPropostaByID.executeQuery()) {
                    if (rs.next()) {
                        p = createProposta(rs);
                        // E lo mettiamo anche nella cache.
                        dataLayer.getCache().add(Proposta.class, p);
                    }
                }
            } catch (SQLException e) {
                throw new DataException("Unable to load proposta by ID", e);
            }
        }
        return p;
    }
}