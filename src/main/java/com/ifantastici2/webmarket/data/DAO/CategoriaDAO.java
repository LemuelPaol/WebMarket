package com.ifantastici2.webmarket.data.DAO;

import com.ifantastici2.webmarket.data.model.Categoria;
import com.ifantastici2.webmarket.framework.data.DataException;
import java.util.List;

public interface CategoriaDAO {
    Categoria createCategoria();

    Categoria getCategoriaByID(int categoria_key) throws DataException;

    List<Categoria> getAllCategorie() throws DataException;
}