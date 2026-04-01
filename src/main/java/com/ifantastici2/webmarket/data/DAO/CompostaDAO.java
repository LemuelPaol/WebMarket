package com.ifantastici2.webmarket.data.DAO;

import com.ifantastici2.webmarket.data.model.Composta;
import com.ifantastici2.webmarket.data.model.Richiesta;
import com.ifantastici2.webmarket.framework.data.DataException;

import java.util.List;

public interface CompostaDAO {
    Composta createComposta();

    void storeComposta(Composta composta) throws DataException;

    List<Composta> getCaratteristicheConValore(Richiesta richiesta) throws DataException;
}