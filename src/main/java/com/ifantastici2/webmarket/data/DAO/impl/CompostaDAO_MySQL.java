package com.ifantastici2.webmarket.data.DAO.impl;

import com.ifantastici2.webmarket.data.DAO.CompostaDAO;
import com.ifantastici2.webmarket.data.model.Composta;
import com.ifantastici2.webmarket.data.model.Richiesta;
import com.ifantastici2.webmarket.data.model.impl.proxy.CompostaProxy;
import com.ifantastici2.webmarket.framework.data.DAO;
import com.ifantastici2.webmarket.framework.data.DataException;
import com.ifantastici2.webmarket.framework.data.DataItemProxy;
import com.ifantastici2.webmarket.framework.data.DataLayer;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CompostaDAO_MySQL extends DAO implements CompostaDAO {
    private PreparedStatement iComposta;
    private PreparedStatement sCaratteristicheConValore;

    public CompostaDAO_MySQL(DataLayer d) {
        super(d);
    }

    @Override
    public void init() throws DataException {
        try {
            super.init();

            sCaratteristicheConValore = connection.prepareStatement("SELECT * FROM composta WHERE ID_richiesta = ?");
            iComposta = connection.prepareStatement("INSERT INTO composta (ID_richiesta, ID_caratteristica, valore) VALUES (?,?,?)");
        } catch (SQLException e) {
            throw new DataException("Error initializing webmarket data layer", e);
        }
    }

    @Override
    public void destroy() throws DataException {
        try {
            sCaratteristicheConValore.close();
            iComposta.close();
        } catch (SQLException e) {
            throw new DataException("Can't destroy prepared statements", e);
        }

        super.destroy();
    }

    @Override
    public Composta createComposta() {
        return new CompostaProxy(getDataLayer());
    }

    public CompostaProxy createComposta(ResultSet rs) throws DataException {
        try {
            CompostaProxy cm = (CompostaProxy) createComposta();

            cm.setRichiesta_key(rs.getInt("ID_richiesta"));
            cm.setCaratteristica_key(rs.getInt("ID_caratteristica"));
            cm.setValore(rs.getString("valore"));

            return cm;
        } catch (SQLException e) {
            throw new DataException("Unable to create Composta object form ResultSet", e);
        }
    }

    @Override
    public void storeComposta(Composta composta) throws DataException {
        // Questo metodo farà solo l'inserimento.

        try {
            iComposta.setInt(1, composta.getRichiesta().getKey());
            iComposta.setInt(2, composta.getCaratteristica().getKey());
            iComposta.setString(3, composta.getValore());

            if (iComposta.executeUpdate() == 1) dataLayer.getCache().add(Composta.class, composta);

            // Se abbiamo un proxy, resettiamo il suo attributo dirty.
            if (composta instanceof DataItemProxy) {
                ((DataItemProxy) composta).setModified(false);
            }
        } catch (SQLException e) {
            throw new DataException("Unable to store composta", e);
        }
    }

    @Override
    public List<Composta> getCaratteristicheConValore(Richiesta richiesta) throws DataException {
        List<Composta> risultato = new ArrayList<>();

        try {
            sCaratteristicheConValore.setInt(1, richiesta.getKey());
            try (ResultSet rs = sCaratteristicheConValore.executeQuery()) {
                while (rs.next()) {
                    risultato.add(createComposta(rs));
                }
            }

            return risultato;
        } catch (SQLException e) {
            throw new DataException("Unable to find caratteristiche con valore from richiesta", e);
        }
    }
}