package com.ifantastici2.webmarket.data.DAO.impl;

import com.ifantastici2.webmarket.data.DAO.OrdinanteDAO;
import com.ifantastici2.webmarket.data.model.Ordinante;
import com.ifantastici2.webmarket.data.model.impl.proxy.OrdinanteProxy;
import com.ifantastici2.webmarket.framework.data.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class OrdinanteDAO_MySQL extends DAO implements OrdinanteDAO {
    private PreparedStatement iOrdinante;
    private PreparedStatement uOrdinante;
    private PreparedStatement dOrdinante;
    private PreparedStatement sOrdinanteByUsername, sOrdinanteByID, sOrdinanti;

    public OrdinanteDAO_MySQL(DataLayer d) {
        super(d);
    }

    @Override
    public void init() throws DataException {
        try {
            super.init();

            iOrdinante = connection.prepareStatement("INSERT INTO ordinante (email, username, password) VALUES (?,?,?)", Statement.RETURN_GENERATED_KEYS);
            uOrdinante = connection.prepareStatement("UPDATE ordinante SET email = ?, username = ?, password = ?, version = ? WHERE ID = ? AND version = ?");
            dOrdinante = connection.prepareStatement("DELETE FROM ordinante WHERE ID = ?");
            sOrdinanteByUsername = connection.prepareStatement("SELECT * FROM ordinante WHERE username = ?");
            sOrdinanteByID = connection.prepareStatement("SELECT * FROM ordinante WHERE ID = ?");
            sOrdinanti = connection.prepareStatement("SELECT ID FROM ordinante");
        } catch (SQLException e) {
            throw new DataException("Error initializing webmarket data layer", e);
        }
    }

    @Override
    public void destroy() throws DataException {
        try {
            iOrdinante.close();
            uOrdinante.close();
            dOrdinante.close();
            sOrdinanteByUsername.close();
            sOrdinanteByID.close();
            sOrdinanti.close();
        } catch (SQLException e) {
            throw new DataException("Can't destroy prepared statements", e);
        }

        super.destroy();
    }

    @Override
    public Ordinante createOrdinante() {
        return new OrdinanteProxy(getDataLayer());
    }

    private OrdinanteProxy createOrdinante(ResultSet rs) throws DataException {
        try {
            OrdinanteProxy o = (OrdinanteProxy) createOrdinante();

            o.setKey(rs.getInt("ID"));
            o.setEmail(rs.getString("email"));
            o.setUsername(rs.getString("username"));
            o.setPassword(rs.getString("password"));
            o.setVersion(rs.getLong("version"));

            return o;
        } catch (SQLException ex) {
            throw new DataException("Unable to create Ordinante object form ResultSet", ex);
        }
    }

    @Override
    public void storeOrdinante(Ordinante ordinante) throws DataException {
        try {
            if (ordinante.getKey() != null && ordinante.getKey() > 0) { // Update.
                // Non facciamo nulla se l'oggetto è un proxy e indica di non aver subito modifiche.
                if (ordinante instanceof DataItemProxy && !((DataItemProxy) ordinante).isModified()) {
                    return;
                }

                uOrdinante.setString(1, ordinante.getEmail());
                uOrdinante.setString(2, ordinante.getUsername());
                uOrdinante.setString(3, ordinante.getPassword());

                long current_version = ordinante.getVersion();
                long next_version = current_version + 1;

                uOrdinante.setLong(4, next_version);
                uOrdinante.setInt(5, ordinante.getKey());
                uOrdinante.setLong(6, current_version);

                if (uOrdinante.executeUpdate() == 0) {
                    throw new OptimisticLockException(ordinante);
                } else {
                    ordinante.setVersion(next_version);
                }
            } else { // Insert.
                iOrdinante.setString(1, ordinante.getEmail());
                iOrdinante.setString(2, ordinante.getUsername());
                iOrdinante.setString(3, ordinante.getPassword());

                if (iOrdinante.executeUpdate() == 1) {
                    // Per leggere la chiave generata dal database
                    // per il record appena inserito, usiamo il metodo
                    // getGeneratedKeys sullo statement.
                    try (ResultSet keys = iOrdinante.getGeneratedKeys()) {
                        // Il valore restituito è un ResultSet con un record
                        // per ciascuna chiave generata (uno solo nel nostro caso).
                        if (keys.next()) {
                            // I campi del record sono le componenti della chiave
                            // (nel nostro caso, un solo intero).
                            int key = keys.getInt(1);
                            // Aggiornaimo la chiave in caso di inserimento.
                            ordinante.setKey(key);
                            // Inseriamo il nuovo oggetto nella cache.
                            dataLayer.getCache().add(Ordinante.class, ordinante);
                        }
                    }
                }
            }

            // Se abbiamo un proxy, resettiamo il suo attributo dirty.
            if (ordinante instanceof DataItemProxy) {
                ((DataItemProxy) ordinante).setModified(false);
            }
        } catch (SQLException | OptimisticLockException e) {
            throw new DataException("Unable to store ordinante", e);
        }
    }

    @Override
    public void deleteOrdinante(Ordinante ordinante) throws DataException {
        try {
            // Lo cancello prima dalla cache.
            dataLayer.getCache().delete(Ordinante.class, ordinante);

            dOrdinante.setInt(1, ordinante.getKey());
            dOrdinante.executeUpdate();
        } catch (SQLException e) {
            throw new DataException("Unable to delete ordinante", e);
        }
    }

    @Override
    public Ordinante getOrdinanteByUsername(String username) throws DataException {
        try {
            sOrdinanteByUsername.setString(1, username);

            try (ResultSet rs = sOrdinanteByUsername.executeQuery()) {
                if (rs.next()) {
                    return createOrdinante(rs);
                }
            }

            return null;
        } catch (SQLException e) {
            throw new DataException("Unable to find user", e);
        }
    }

    @Override
    public Ordinante getOrdinanteByID(int ordinante_key) throws DataException {
        Ordinante o = null;

        // Prima vediamo se l'oggetto è già stato caricato.
        if (dataLayer.getCache().has(Ordinante.class, ordinante_key)) {
            o = dataLayer.getCache().get(Ordinante.class, ordinante_key);
        } else {
            // Altrimenti lo carichiamo dal database.
            try {
                sOrdinanteByID.setInt(1, ordinante_key);
                try (ResultSet rs = sOrdinanteByID.executeQuery()) {
                    if (rs.next()) {
                        o = createOrdinante(rs);
                        // E lo mettiamo anche nella cache.
                        dataLayer.getCache().add(Ordinante.class, o);
                    }
                }
            } catch (SQLException ex) {
                throw new DataException("Unable to load ordinante by ID", ex);
            }
        }
        return o;
    }

    @Override
    public List<Ordinante> getAllOrdinanti() throws DataException {
        List<Ordinante> risultato = new ArrayList<>();

        try {
            try (ResultSet rs = sOrdinanti.executeQuery()) {
                while (rs.next()) {
                    risultato.add(getOrdinanteByID(rs.getInt("ID")));
                }
            }

            return risultato;
        } catch (SQLException e) {
            throw new DataException("Unable to find ordinanti", e);
        }
    }
}