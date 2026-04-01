package com.ifantastici2.webmarket.data.DAO;

import com.ifantastici2.webmarket.data.model.Caratteristica;
import com.ifantastici2.webmarket.data.model.Categoria;
import com.ifantastici2.webmarket.framework.data.DataException;
import java.util.List;

public interface CaratteristicaDAO {
    Caratteristica createCaratteristica();

    Caratteristica getCaratteristicaByID(int caratteristica_key) throws DataException;

    List<Caratteristica> getCaratteristicheByCategoria(Categoria categoria) throws DataException;
}