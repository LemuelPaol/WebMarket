package com.ifantastici2.webmarket.application;

import com.ifantastici2.webmarket.data.DAO.*;
import com.ifantastici2.webmarket.data.DAO.impl.*;
import com.ifantastici2.webmarket.data.model.*;
import com.ifantastici2.webmarket.framework.data.DataException;
import com.ifantastici2.webmarket.framework.data.DataLayer;
import java.sql.SQLException;
import javax.sql.DataSource;

public class ApplicationDataLayer extends DataLayer {
    public ApplicationDataLayer(DataSource datasource) throws SQLException {
        super(datasource);
    }

    @Override
    public void init() throws DataException {
        registerDAO(Amministratore.class, new AmministratoreDAO_MySQL(this));
        registerDAO(Tecnico.class, new TecnicoDAO_MySQL(this));
        registerDAO(Ordinante.class, new OrdinanteDAO_MySQL(this));
        registerDAO(Richiesta.class, new RichiestaDAO_MySQL(this));
        registerDAO(Proposta.class, new PropostaDAO_MySQL(this));
        registerDAO(Categoria.class, new CategoriaDAO_MySQL(this));
        registerDAO(Caratteristica.class, new CaratteristicaDAO_MySQL(this));
        registerDAO(Composta.class, new CompostaDAO_MySQL(this));
    }

    public AmministratoreDAO getAmministratoreDAO() {
        return (AmministratoreDAO) getDAO(Amministratore.class);
    }

    public TecnicoDAO getTecnicoDAO() {
        return (TecnicoDAO) getDAO(Tecnico.class);
    }

    public OrdinanteDAO getOrdinanteDAO() {
        return (OrdinanteDAO) getDAO(Ordinante.class);
    }

    public RichiestaDAO getRichiestaDAO() {
        return (RichiestaDAO) getDAO(Richiesta.class);
    }

    public PropostaDAO getPropostaDAO() {
        return (PropostaDAO) getDAO(Proposta.class);
    }

    public CategoriaDAO getCategoriaDAO() {
        return (CategoriaDAO) getDAO(Categoria.class);
    }

    public CaratteristicaDAO getCaratteristicaDAO() {
        return (CaratteristicaDAO) getDAO(Caratteristica.class);
    }

    public CompostaDAO getCompostaDAO() {
        return (CompostaDAO) getDAO(Composta.class);
    }
}