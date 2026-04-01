package com.ifantastici2.webmarket.data.DAO;

import com.ifantastici2.webmarket.data.model.Ordinante;
import com.ifantastici2.webmarket.data.model.Richiesta;
import com.ifantastici2.webmarket.data.model.Tecnico;
import com.ifantastici2.webmarket.framework.data.DataException;
import java.util.List;

public interface RichiestaDAO {
    Richiesta createRichiesta();

    int storeRichiesta(Richiesta richiesta) throws DataException;

    Richiesta getRichiestaByID(int richiesta_key) throws DataException;

    List<Richiesta> getRichiesteInCorsoByOrdinante(Ordinante ordinante) throws DataException;

    List<Richiesta> getRichiesteChiuseByOrdinante(Ordinante ordinante) throws DataException;

    List<Richiesta> getRichiesteIncaricateByTecnico(Tecnico tecnico) throws DataException;

    List<Richiesta> getRichiesteNonAssegnate() throws DataException;
}