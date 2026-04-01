package com.ifantastici2.webmarket.data.DAO;

import com.ifantastici2.webmarket.data.model.Amministratore;
import com.ifantastici2.webmarket.framework.data.DataException;

public interface AmministratoreDAO {
    Amministratore createAmministratore();

    Amministratore getAmministratoreByUsername(String username) throws DataException;
}