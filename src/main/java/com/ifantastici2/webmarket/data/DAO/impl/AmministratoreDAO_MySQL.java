package com.ifantastici2.webmarket.data.DAO.impl;

import com.ifantastici2.webmarket.data.DAO.AmministratoreDAO;
import com.ifantastici2.webmarket.data.model.Amministratore;
import com.ifantastici2.webmarket.data.model.impl.proxy.AmministratoreProxy;
import com.ifantastici2.webmarket.framework.data.DAO;
import com.ifantastici2.webmarket.framework.data.DataException;
import com.ifantastici2.webmarket.framework.data.DataLayer;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AmministratoreDAO_MySQL extends DAO implements AmministratoreDAO {
    private PreparedStatement sAmministratoreByUsername;

    public AmministratoreDAO_MySQL(DataLayer d) {
        super(d);
    }

    @Override
    public void init() throws DataException {
        try {
            super.init();

            sAmministratoreByUsername = connection.prepareStatement("SELECT * FROM amministratore WHERE username = ?");
        } catch (SQLException e) {
            throw new DataException("Error initializing webmarket data layer", e);
        }
    }

    @Override
    public void destroy() throws DataException {
        try {
            sAmministratoreByUsername.close();
        } catch (SQLException e) {
            throw new DataException("Can't destroy prepared statements", e);
        }

        super.destroy();
    }

    @Override
    public Amministratore createAmministratore() {
        return new AmministratoreProxy(getDataLayer());
    }

    private AmministratoreProxy createAmministratore(ResultSet rs) throws DataException {
        try {
            AmministratoreProxy a = (AmministratoreProxy) createAmministratore();

            a.setKey(rs.getInt("ID"));
            a.setEmail(rs.getString("email"));
            a.setUsername(rs.getString("username"));
            a.setPassword(rs.getString("password"));

            return a;
        } catch (SQLException ex) {
            throw new DataException("Unable to create Amministratore object form ResultSet", ex);
        }
    }

    @Override
    public Amministratore getAmministratoreByUsername(String username) throws DataException {
        try {
            sAmministratoreByUsername.setString(1, username);

            try (ResultSet rs = sAmministratoreByUsername.executeQuery()) {
                if (rs.next()) {
                    return createAmministratore(rs);
                }
            }

            return null;
        } catch (SQLException e) {
            throw new DataException("Unable to find user", e);
        }
    }
}