package com.ifantastici2.webmarket.data.DAO.impl;

import com.ifantastici2.webmarket.data.DAO.TecnicoDAO;
import com.ifantastici2.webmarket.data.model.Tecnico;
import com.ifantastici2.webmarket.data.model.impl.proxy.TecnicoProxy;
import com.ifantastici2.webmarket.framework.data.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TecnicoDAO_MySQL extends DAO implements TecnicoDAO {
    private PreparedStatement iTecnico;
    private PreparedStatement uTecnico;
    private PreparedStatement dTecnico;
    private PreparedStatement sTecnicoByUsername, sTecnicoByID, sTecnici;

    public TecnicoDAO_MySQL(DataLayer d) {
        super(d);
    }

    @Override
    public void init() throws DataException {
        try {
            super.init();

            iTecnico = connection.prepareStatement("INSERT INTO tecnico (email, username, password) VALUES (?,?,?)", Statement.RETURN_GENERATED_KEYS);
            uTecnico = connection.prepareStatement("UPDATE tecnico SET email = ?, username = ?, password = ?, version = ? WHERE ID = ? AND version = ?");
            dTecnico = connection.prepareStatement("DELETE FROM tecnico WHERE ID = ?");
            sTecnicoByUsername = connection.prepareStatement("SELECT * FROM tecnico WHERE username = ?");
            sTecnicoByID = connection.prepareStatement("SELECT * FROM tecnico WHERE ID = ?");
            sTecnici = connection.prepareStatement("SELECT ID FROM tecnico");
        } catch (SQLException e) {
            throw new DataException("Error initializing webmarket data layer", e);
        }
    }

    @Override
    public void destroy() throws DataException {
        try {
            iTecnico.close();
            uTecnico.close();
            dTecnico.close();
            sTecnicoByUsername.close();
            sTecnicoByID.close();
            sTecnici.close();
        } catch (SQLException e) {
            throw new DataException("Can't destroy prepared statements", e);
        }

        super.destroy();
    }

    @Override
    public Tecnico createTecnico() {
        return new TecnicoProxy(getDataLayer());
    }

    private TecnicoProxy createTecnico(ResultSet rs) throws DataException {
        try {
            TecnicoProxy t = (TecnicoProxy) createTecnico();

            t.setKey(rs.getInt("ID"));
            t.setEmail(rs.getString("email"));
            t.setUsername(rs.getString("username"));
            t.setPassword(rs.getString("password"));
            t.setVersion(rs.getLong("version"));

            return t;
        } catch (SQLException e) {
            throw new DataException("Unable to create Tecnico object form ResultSet", e);
        }
    }

    @Override
    public void storeTecnico(Tecnico tecnico) throws DataException {
        try {
            if (tecnico.getKey() != null && tecnico.getKey() > 0) { // Update.
                // Non facciamo nulla se l'oggetto è un proxy e indica di non aver subito modifiche.
                if (tecnico instanceof DataItemProxy && !((DataItemProxy) tecnico).isModified()) {
                    return;
                }

                uTecnico.setString(1, tecnico.getEmail());
                uTecnico.setString(2, tecnico.getUsername());
                uTecnico.setString(3, tecnico.getPassword());

                long current_version = tecnico.getVersion();
                long next_version = current_version + 1;

                uTecnico.setLong(4, next_version);
                uTecnico.setInt(5, tecnico.getKey());
                uTecnico.setLong(6, current_version);

                if (uTecnico.executeUpdate() == 0) {
                    throw new OptimisticLockException(tecnico);
                } else {
                    tecnico.setVersion(next_version);
                }
            } else { // Insert.
                iTecnico.setString(1, tecnico.getEmail());
                iTecnico.setString(2, tecnico.getUsername());
                iTecnico.setString(3, tecnico.getPassword());

                if (iTecnico.executeUpdate() == 1) {
                    // Per leggere la chiave generata dal database
                    // per il record appena inserito, usiamo il metodo
                    // getGeneratedKeys sullo statement.
                    try (ResultSet keys = iTecnico.getGeneratedKeys()) {
                        // Il valore restituito è un ResultSet con un record
                        // per ciascuna chiave generata (uno solo nel nostro caso).
                        if (keys.next()) {
                            // I campi del record sono le componenti della chiave
                            // (nel nostro caso, un solo intero).
                            int key = keys.getInt(1);
                            // Aggiornaimo la chiave in caso di inserimento.
                            tecnico.setKey(key);
                            // Inseriamo il nuovo oggetto nella cache.
                            dataLayer.getCache().add(Tecnico.class, tecnico);
                        }
                    }
                }
            }

            // Se abbiamo un proxy, resettiamo il suo attributo dirty.
            if (tecnico instanceof DataItemProxy) {
                ((DataItemProxy) tecnico).setModified(false);
            }
        } catch (SQLException | OptimisticLockException e) {
            throw new DataException("Unable to store tecnico", e);
        }
    }

    @Override
    public void deleteTecnico(Tecnico tecnico) throws DataException {
        try {
            // Lo cancello prima dalla cache.
            dataLayer.getCache().delete(Tecnico.class, tecnico);

            dTecnico.setInt(1, tecnico.getKey());
            dTecnico.executeUpdate();
        } catch (SQLException e) {
            throw new DataException("Unable to delete tecnico", e);
        }
    }

    @Override
    public Tecnico getTecnicoByUsername(String username) throws DataException {
        try {
            sTecnicoByUsername.setString(1, username);

            try (ResultSet rs = sTecnicoByUsername.executeQuery()) {
                if (rs.next()) {
                    return createTecnico(rs);
                }
            }

            return null;
        } catch (SQLException e) {
            throw new DataException("Unable to find user", e);
        }
    }

    @Override
    public Tecnico getTecnicoByID(int tecnico_key) throws DataException {
        Tecnico t = null;

        // Prima vediamo se l'oggetto è già stato caricato.
        if (dataLayer.getCache().has(Tecnico.class, tecnico_key)) {
            t = dataLayer.getCache().get(Tecnico.class, tecnico_key);
        } else {
            // Altrimenti lo carichiamo dal database.
            try {
                sTecnicoByID.setInt(1, tecnico_key);
                try (ResultSet rs = sTecnicoByID.executeQuery()) {
                    if (rs.next()) {
                        t = createTecnico(rs);
                        // E lo mettiamo anche nella cache.
                        dataLayer.getCache().add(Tecnico.class, t);
                    }
                }
            } catch (SQLException e) {
                throw new DataException("Unable to load tecnico by ID", e);
            }
        }
        return t;
    }

    @Override
    public List<Tecnico> getAllTecnici() throws DataException {
        List<Tecnico> risultato = new ArrayList<>();

        try {
            try (ResultSet rs = sTecnici.executeQuery()) {
                while (rs.next()) {
                    risultato.add(getTecnicoByID(rs.getInt("ID")));
                }
            }

            return risultato;
        } catch (SQLException e) {
            throw new DataException("Unable to find tecnici", e);
        }
    }
}