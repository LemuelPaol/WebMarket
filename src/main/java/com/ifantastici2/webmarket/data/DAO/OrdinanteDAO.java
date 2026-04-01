package com.ifantastici2.webmarket.data.DAO;

import com.ifantastici2.webmarket.data.model.Ordinante;
import com.ifantastici2.webmarket.data.model.Tecnico;
import com.ifantastici2.webmarket.framework.data.DataException;

import java.util.List;

public interface OrdinanteDAO {
    Ordinante createOrdinante();

    void storeOrdinante(Ordinante ordinante) throws DataException;

    void deleteOrdinante(Ordinante ordinante) throws DataException;

    Ordinante getOrdinanteByUsername(String username) throws DataException;

    Ordinante getOrdinanteByID(int ordinante_key) throws DataException;

    List<Ordinante> getAllOrdinanti() throws DataException;
}