package com.ifantastici2.webmarket.data.DAO.impl;

import com.ifantastici2.webmarket.data.DAO.RichiestaDAO;
import com.ifantastici2.webmarket.data.model.Ordinante;
import com.ifantastici2.webmarket.data.model.Richiesta;
import com.ifantastici2.webmarket.data.model.StatoRichiesta;
import com.ifantastici2.webmarket.data.model.Tecnico;
import com.ifantastici2.webmarket.data.model.impl.proxy.RichiestaProxy;
import com.ifantastici2.webmarket.framework.data.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RichiestaDAO_MySQL extends DAO implements RichiestaDAO {
    private PreparedStatement iRichiesta;
    private PreparedStatement uRichiesta;
    private PreparedStatement sRichiestaByID, sRichiesteInCorsoByOrdinante, sRichiesteChiuseByOrdinante, sRichiesteIncaricateByTecnico, sRichiesteNonAssegnate;

    public RichiestaDAO_MySQL(DataLayer d) {
        super(d);
    }

    @Override
    public void init() throws DataException {
        try {
            super.init();

            iRichiesta = connection.prepareStatement("INSERT INTO richiesta (note, ID_ordinante, ID_categoria) VALUES (?,?,?)", Statement.RETURN_GENERATED_KEYS);
            uRichiesta = connection.prepareStatement("UPDATE richiesta SET stato = ?, ID_tecnico = ?, ID_proposta = ?, version = ? WHERE ID = ? AND version = ?");
            sRichiestaByID = connection.prepareStatement("SELECT * FROM richiesta WHERE ID = ?");
            sRichiesteInCorsoByOrdinante = connection.prepareStatement("SELECT ID FROM richiesta WHERE ID_ordinante = ? AND (NOT stato = 'Accettata') AND (NOT stato = 'Rifiutata (prodotto non conforme)') AND (NOT stato = 'Rifiutata (prodotto danneggiato)') AND (NOT stato = 'Rifiutata (scatola aperta)')");
            sRichiesteChiuseByOrdinante = connection.prepareStatement("SELECT ID FROM richiesta WHERE ID_ordinante = ? AND (stato = 'Accettata' OR stato = 'Rifiutata (prodotto non conforme)' OR stato = 'Rifiutata (prodotto danneggiato)' OR stato = 'Rifiutata (scatola aperta)')");
            sRichiesteIncaricateByTecnico = connection.prepareStatement("SELECT ID FROM richiesta WHERE ID_tecnico = ? AND (NOT stato = 'Accettata') AND (NOT stato = 'Rifiutata (prodotto non conforme)') AND (NOT stato = 'Rifiutata (prodotto danneggiato)') AND (NOT stato = 'Rifiutata (scatola aperta)')");
            sRichiesteNonAssegnate = connection.prepareStatement("SELECT ID FROM richiesta WHERE ID_tecnico IS NULL");
        } catch (SQLException e) {
            throw new DataException("Error initializing webmarket data layer", e);
        }
    }

    @Override
    public void destroy() throws DataException {
        try {
            iRichiesta.close();
            uRichiesta.close();
            sRichiestaByID.close();
            sRichiesteInCorsoByOrdinante.close();
            sRichiesteChiuseByOrdinante.close();
            sRichiesteIncaricateByTecnico.close();
            sRichiesteNonAssegnate.close();
        } catch (SQLException e) {
            throw new DataException("Can't destroy prepared statements", e);
        }

        super.destroy();
    }

    @Override
    public Richiesta createRichiesta() {
        return new RichiestaProxy(getDataLayer());
    }

    private RichiestaProxy createRichiesta(ResultSet rs) throws DataException {
        try {
            RichiestaProxy r = (RichiestaProxy) createRichiesta();

            r.setKey(rs.getInt("ID"));
            r.setDataOra(rs.getTimestamp("data_ora").toLocalDateTime());

            StatoRichiesta statoRichiesta = null;
            switch (rs.getString("stato")) {
                case "Non assegnata":
                    statoRichiesta = StatoRichiesta.NON_ASSEGNATA;
                    break;
                case "In attesa di risposta":
                    statoRichiesta = StatoRichiesta.IN_ATTESA;
                    break;
                case "Proposta ricevuta":
                    statoRichiesta = StatoRichiesta.PROPOSTA_RICEVUTA;
                    break;
                case "Ordinato":
                    statoRichiesta = StatoRichiesta.ORDINATO;
                    break;
                case "Accettata":
                    statoRichiesta = StatoRichiesta.RICHIESTA_ACCETTATA;
                    break;
                case "Rifiutata (prodotto non conforme)":
                    statoRichiesta = StatoRichiesta.RICHIESTA_RIFIUTATA_NON_CONFORME;
                    break;
                case "Rifiutata (prodotto danneggiato)":
                    statoRichiesta = StatoRichiesta.RICHIESTA_RIFIUTATA_DANNEGGIATO;
                    break;
                case "Rifiutata (scatola aperta)":
                    statoRichiesta = StatoRichiesta.RICHIESTA_RIFIUTATA_SCATOLA_APERTA;
                    break;
                default:
                    break;
            }
            r.setStatoRichiesta(statoRichiesta);

            r.setNote(rs.getString("note"));
            r.setTecnico_key(rs.getInt("ID_tecnico"));
            r.setOrdinante_key(rs.getInt("ID_ordinante"));
            r.setProposta_key(rs.getInt("ID_proposta"));
            r.setCategoria_key(rs.getInt("ID_categoria"));
            r.setVersion(rs.getLong("version"));

            return r;
        } catch (SQLException e) {
            throw new DataException("Unable to create Richiesta object form ResultSet", e);
        }
    }

    @Override
    public int storeRichiesta(Richiesta richiesta) throws DataException {
        /*
        * Questa variabile locale verrà utilizzata soltanto per l'inserimento (nell'aggiornamento rimarrà a 0). Nello
        * specifico, conterrà l'ID della richiesta appena aggiunta.
         */
        int risultato = 0;

        try {
            if (richiesta.getKey() != null && richiesta.getKey() > 0) { // Update.
                // Non facciamo nulla se l'oggetto è un proxy e indica di non aver subito modifiche.
                if (richiesta instanceof DataItemProxy && !((DataItemProxy) richiesta).isModified()) {
                    return 0;
                }

                // Non facciamo nulla se l'oggetto è un proxy e indica di non aver subito modifiche.
                if (richiesta instanceof DataItemProxy && !((DataItemProxy) richiesta).isModified()) {
                    return 0;
                }

                uRichiesta.setString(1, String.valueOf(richiesta.getStatoRichiesta().getStatoRichiesta()));

                if (richiesta.getTecnico() == null) {
                    uRichiesta.setNull(2, Types.INTEGER);
                }
                else {
                    uRichiesta.setInt(2, richiesta.getTecnico().getKey());
                }

                if (richiesta.getProposta() == null) {
                    uRichiesta.setNull(3, Types.INTEGER);
                }
                else {
                    uRichiesta.setInt(3, richiesta.getProposta().getKey());
                }

                long current_version = richiesta.getVersion();
                long next_version = current_version + 1;

                uRichiesta.setLong(4, next_version);
                uRichiesta.setInt(5, richiesta.getKey());
                uRichiesta.setLong(6, current_version);

                if (uRichiesta.executeUpdate() == 0) {
                    throw new OptimisticLockException(richiesta);
                } else {
                    richiesta.setVersion(next_version);
                }
            } else { // Insert.
                iRichiesta.setString(1, (richiesta.getNote().length() == 0) ? null : richiesta.getNote());
                iRichiesta.setInt(2, richiesta.getOrdinante().getKey());
                iRichiesta.setInt(3, richiesta.getCategoria().getKey());

                if (iRichiesta.executeUpdate() == 1) {
                    // Per leggere la chiave generata dal database
                    // per il record appena inserito, usiamo il metodo
                    // getGeneratedKeys sullo statement.
                    try (ResultSet keys = iRichiesta.getGeneratedKeys()) {
                        // Il valore restituito è un ResultSet con un record
                        // per ciascuna chiave generata (uno solo nel nostro caso).
                        if (keys.next()) {
                            // I campi del record sono le componenti della chiave
                            // (nel nostro caso, un solo intero).
                            risultato = keys.getInt(1);
                            // Aggiornaimo la chiave in caso di inserimento.
                            richiesta.setKey(risultato);
                            // Inseriamo il nuovo oggetto nella cache.
                            dataLayer.getCache().add(Richiesta.class, richiesta);
                        }
                    }
                }
            }

            // Se abbiamo un proxy, resettiamo il suo attributo dirty.
            if (richiesta instanceof DataItemProxy) {
                ((DataItemProxy) richiesta).setModified(false);
            }

            return risultato;
        } catch (SQLException | OptimisticLockException e) {
            throw new DataException("Unable to store richiesta", e);
        }
    }

    @Override
    public Richiesta getRichiestaByID(int richiesta_key) throws DataException {
        Richiesta r = null;

        // Prima vediamo se l'oggetto è già stato caricato.
        if (dataLayer.getCache().has(Richiesta.class, richiesta_key)) {
            r = dataLayer.getCache().get(Richiesta.class, richiesta_key);
        } else {
            // Altrimenti lo carichiamo dal database.
            try {
                sRichiestaByID.setInt(1, richiesta_key);
                try (ResultSet rs = sRichiestaByID.executeQuery()) {
                    if (rs.next()) {
                        r = createRichiesta(rs);
                        // E lo mettiamo anche nella cache.
                        dataLayer.getCache().add(Richiesta.class, r);
                    }
                }
            } catch (SQLException e) {
                throw new DataException("Unable to load richiesta by ID", e);
            }
        }
        return r;
    }

    @Override
    public List<Richiesta> getRichiesteInCorsoByOrdinante(Ordinante ordinante) throws DataException {
        List<Richiesta> risultato = new ArrayList<>();

        try {
            sRichiesteInCorsoByOrdinante.setInt(1, ordinante.getKey());
            try (ResultSet rs = sRichiesteInCorsoByOrdinante.executeQuery()) {
                while (rs.next()) {
                    risultato.add(getRichiestaByID(rs.getInt("ID")));
                }
            }

            return risultato;
        } catch (SQLException e) {
            throw new DataException("Unable to find richieste", e);
        }
    }

    @Override
    public List<Richiesta> getRichiesteChiuseByOrdinante(Ordinante ordinante) throws DataException {
        List<Richiesta> risultato = new ArrayList<>();

        try {
            sRichiesteChiuseByOrdinante.setInt(1, ordinante.getKey());
            try (ResultSet rs = sRichiesteChiuseByOrdinante.executeQuery()) {
                while (rs.next()) {
                    risultato.add(getRichiestaByID(rs.getInt("ID")));
                }
            }

            return risultato;
        } catch (SQLException e) {
            throw new DataException("Unable to find richieste", e);
        }
    }

    @Override
    public List<Richiesta> getRichiesteIncaricateByTecnico(Tecnico tecnico) throws DataException {
        List<Richiesta> risultato = new ArrayList<>();

        try {
            sRichiesteIncaricateByTecnico.setInt(1, tecnico.getKey());
            try (ResultSet rs = sRichiesteIncaricateByTecnico.executeQuery()) {
                while (rs.next()) {
                    risultato.add(getRichiestaByID(rs.getInt("ID")));
                }
            }

            return risultato;
        } catch (SQLException e) {
            throw new DataException("Unable to find richieste", e);
        }
    }

    @Override
    public List<Richiesta> getRichiesteNonAssegnate() throws DataException {
        List<Richiesta> risultato = new ArrayList<>();

        try {
            try (ResultSet rs = sRichiesteNonAssegnate.executeQuery()) {
                while (rs.next()) {
                    risultato.add(getRichiestaByID(rs.getInt("ID")));
                }
            }

            return risultato;
        } catch (SQLException e) {
            throw new DataException("Unable to find richieste", e);
        }
    }
}
