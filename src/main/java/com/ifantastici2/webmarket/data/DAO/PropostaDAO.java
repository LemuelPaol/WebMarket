package com.ifantastici2.webmarket.data.DAO;

import com.ifantastici2.webmarket.data.model.Proposta;
import com.ifantastici2.webmarket.framework.data.DataException;

public interface PropostaDAO {
    Proposta createProposta();

    int storeProposta(Proposta proposta) throws DataException;

    Proposta getPropostaByID(int proposta_key) throws DataException;
}