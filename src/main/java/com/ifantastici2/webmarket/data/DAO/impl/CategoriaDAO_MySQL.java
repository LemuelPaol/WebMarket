package com.ifantastici2.webmarket.data.DAO.impl;

import com.ifantastici2.webmarket.data.DAO.CategoriaDAO;
import com.ifantastici2.webmarket.data.model.Categoria;
import com.ifantastici2.webmarket.data.model.impl.proxy.CategoriaProxy;
import com.ifantastici2.webmarket.framework.data.DAO;
import com.ifantastici2.webmarket.framework.data.DataException;
import com.ifantastici2.webmarket.framework.data.DataLayer;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO_MySQL extends DAO implements CategoriaDAO {
    private PreparedStatement sCategoriaByID, sCategorie;

    public CategoriaDAO_MySQL(DataLayer d) {
        super(d);
    }

    @Override
    public void init() throws DataException {
        try {
            super.init();

            sCategoriaByID = connection.prepareStatement("SELECT * FROM categoria WHERE ID = ?");
            sCategorie = connection.prepareStatement("SELECT ID FROM categoria");
        } catch (SQLException e) {
            throw new DataException("Error initializing webmarket data layer", e);
        }
    }

    @Override
    public void destroy() throws DataException {
        try {
            sCategoriaByID.close();
            sCategorie.close();
        } catch (SQLException e) {
            throw new DataException("Can't destroy prepared statements", e);
        }

        super.destroy();
    }

    @Override
    public Categoria createCategoria() {
        return new CategoriaProxy(getDataLayer());
    }

    private CategoriaProxy createCategoria(ResultSet rs) throws DataException {
        try {
            CategoriaProxy c = (CategoriaProxy) createCategoria();

            c.setKey(rs.getInt("ID"));
            c.setNome(rs.getString("nome"));

            return c;
        } catch (SQLException e) {
            throw new DataException("Unable to create Categoria object form ResultSet", e);
        }
    }

    @Override
    public Categoria getCategoriaByID(int categoria_key) throws DataException {
        Categoria c = null;

        // Prima vediamo se l'oggetto è già stato caricato.
        if (dataLayer.getCache().has(Categoria.class, categoria_key)) {
            c = dataLayer.getCache().get(Categoria.class, categoria_key);
        } else {
            // Altrimenti lo carichiamo dal database.
            try {
                sCategoriaByID.setInt(1, categoria_key);
                try (ResultSet rs = sCategoriaByID.executeQuery()) {
                    if (rs.next()) {
                        c = createCategoria(rs);
                        // E lo mettiamo anche nella cache.
                        dataLayer.getCache().add(Categoria.class, c);
                    }
                }
            } catch (SQLException e) {
                throw new DataException("Unable to load categoria by ID", e);
            }
        }
        return c;
    }

    @Override
    public List<Categoria> getAllCategorie() throws DataException {
        List<Categoria> risultato = new ArrayList<>();

        try {
            try (ResultSet rs = sCategorie.executeQuery()) {
                while (rs.next()) {
                    risultato.add(getCategoriaByID(rs.getInt("ID")));
                }
            }

            return risultato;
        } catch (SQLException e) {
            throw new DataException("Unable to find categorie", e);
        }
    }
}
