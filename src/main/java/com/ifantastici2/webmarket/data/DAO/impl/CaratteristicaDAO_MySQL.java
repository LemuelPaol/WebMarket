package com.ifantastici2.webmarket.data.DAO.impl;

import com.ifantastici2.webmarket.data.DAO.CaratteristicaDAO;
import com.ifantastici2.webmarket.data.model.Caratteristica;
import com.ifantastici2.webmarket.data.model.Categoria;
import com.ifantastici2.webmarket.data.model.impl.proxy.CaratteristicaProxy;
import com.ifantastici2.webmarket.framework.data.DAO;
import com.ifantastici2.webmarket.framework.data.DataException;
import com.ifantastici2.webmarket.framework.data.DataLayer;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CaratteristicaDAO_MySQL extends DAO implements CaratteristicaDAO {
    private PreparedStatement sCaratteristicaByID, sCaratteristicheByCategoria;

    public CaratteristicaDAO_MySQL(DataLayer d) {
        super(d);
    }

    @Override
    public void init() throws DataException {
        try {
            super.init();

            sCaratteristicaByID = connection.prepareStatement("SELECT * FROM caratteristica WHERE ID = ?");
            sCaratteristicheByCategoria = connection.prepareStatement("SELECT ID FROM caratteristica WHERE ID_categoria = ?");
        } catch (SQLException e) {
            throw new DataException("Error initializing webmarket data layer", e);
        }
    }

    @Override
    public void destroy() throws DataException {
        try {
            sCaratteristicaByID.close();
            sCaratteristicheByCategoria.close();
        } catch (SQLException e) {
            throw new DataException("Can't destroy prepared statements", e);
        }

        super.destroy();
    }

    @Override
    public Caratteristica createCaratteristica() {
        return new CaratteristicaProxy(getDataLayer());
    }

    public CaratteristicaProxy createCaratteristica(ResultSet rs) throws DataException {
        try {
            CaratteristicaProxy cr = (CaratteristicaProxy) createCaratteristica();

            cr.setKey(rs.getInt("ID"));
            cr.setNome(rs.getString("nome"));
            cr.setCategoria_key(rs.getInt("ID_categoria"));

            return cr;
        } catch (SQLException e) {
            throw new DataException("Unable to create Caratteristica object form ResultSet", e);
        }
    }

    @Override
    public Caratteristica getCaratteristicaByID(int caratteristica_key) throws DataException {
        Caratteristica cr = null;

        // Prima vediamo se l'oggetto è già stato caricato.
        if (dataLayer.getCache().has(Caratteristica.class, caratteristica_key)) {
            cr = dataLayer.getCache().get(Caratteristica.class, caratteristica_key);
        } else {
            // Altrimenti lo carichiamo dal database.
            try {
                sCaratteristicaByID.setInt(1, caratteristica_key);
                try (ResultSet rs = sCaratteristicaByID.executeQuery()) {
                    if (rs.next()) {
                        cr = createCaratteristica(rs);
                        // E lo mettiamo anche nella cache.
                        dataLayer.getCache().add(Caratteristica.class, cr);
                    }
                }
            } catch (SQLException e) {
                throw new DataException("Unable to load caratteristica by ID", e);
            }
        }
        return cr;
    }

    @Override
    public List<Caratteristica> getCaratteristicheByCategoria(Categoria categoria) throws DataException {
        List<Caratteristica> risultato = new ArrayList<>();

        try {
            sCaratteristicheByCategoria.setInt(1, categoria.getKey());
            try (ResultSet rs = sCaratteristicheByCategoria.executeQuery()) {
                while (rs.next()) {
                    risultato.add(getCaratteristicaByID(rs.getInt("ID")));
                }
            }

            return risultato;
        } catch (SQLException e) {
            throw new DataException("Unable to find caratteristiche", e);
        }
    }
}
