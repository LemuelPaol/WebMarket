package com.ifantastici2.webmarket.data.DAO;

import com.ifantastici2.webmarket.data.model.Tecnico;
import com.ifantastici2.webmarket.framework.data.DataException;
import java.util.List;

public interface TecnicoDAO {
    Tecnico createTecnico();

    void storeTecnico(Tecnico tecnico) throws DataException;

    void deleteTecnico(Tecnico tecnico) throws DataException;

    Tecnico getTecnicoByUsername(String username) throws DataException;

    Tecnico getTecnicoByID(int tecnico_key) throws DataException;

    List<Tecnico> getAllTecnici() throws DataException;
}