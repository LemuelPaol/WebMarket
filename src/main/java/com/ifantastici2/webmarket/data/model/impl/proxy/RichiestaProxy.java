package com.ifantastici2.webmarket.data.model.impl.proxy;

import com.ifantastici2.webmarket.data.DAO.CategoriaDAO;
import com.ifantastici2.webmarket.data.DAO.OrdinanteDAO;
import com.ifantastici2.webmarket.data.DAO.PropostaDAO;
import com.ifantastici2.webmarket.data.DAO.TecnicoDAO;
import com.ifantastici2.webmarket.data.model.*;
import com.ifantastici2.webmarket.data.model.impl.RichiestaImpl;
import com.ifantastici2.webmarket.framework.data.DataException;
import com.ifantastici2.webmarket.framework.data.DataItemProxy;
import com.ifantastici2.webmarket.framework.data.DataLayer;
import java.time.LocalDateTime;
import java.util.logging.Logger;

public class RichiestaProxy extends RichiestaImpl implements DataItemProxy {
    protected boolean modified;
    protected DataLayer dataLayer;
    protected int tecnico_key = 0;
    protected int proposta_key = 0;
    protected int ordinante_key = 0;
    protected int categoria_key = 0;

    public RichiestaProxy(DataLayer d) {
        super();
        this.dataLayer = d;
        this.modified = false;
        this.tecnico_key = 0;
        this.proposta_key = 0;
        this.ordinante_key = 0;
        this.categoria_key = 0;
    }

    @Override
    public void setKey(Integer key) {
        super.setKey(key);
        this.modified = true;
    }

    @Override
    public void setDataOra(LocalDateTime dataOra) {
        super.setDataOra(dataOra);
        this.modified = true;
    }

    @Override
    public void setStatoRichiesta(StatoRichiesta statoRichiesta) {
        super.setStatoRichiesta(statoRichiesta);
        this.modified = true;
    }

    @Override
    public void setNote(String note) {
        super.setNote(note);
        this.modified = true;
    }

    @Override
    public Tecnico getTecnico() {
        if (super.getTecnico() == null && tecnico_key > 0) {
            try {
                Tecnico tecnico = ((TecnicoDAO) dataLayer.getDAO(Tecnico.class)).getTecnicoByID(tecnico_key);
                super.setTecnico(tecnico);
            } catch (DataException e) {
                Logger.getLogger(RichiestaProxy.class.getName()).log(java.util.logging.Level.SEVERE, null, e);
            }
        }

        return super.getTecnico();
    }

    @Override
    public void setTecnico(Tecnico tecnico) {
        super.setTecnico(tecnico);
        this.tecnico_key = tecnico.getKey();
        this.modified = true;
    }

    @Override
    public Ordinante getOrdinante() {
        if (super.getOrdinante() == null && ordinante_key > 0) {
            try {
                Ordinante ordinante = ((OrdinanteDAO) dataLayer.getDAO(Ordinante.class)).getOrdinanteByID(ordinante_key);
                super.setOrdinante(ordinante);
            } catch (DataException e) {
                Logger.getLogger(RichiestaProxy.class.getName()).log(java.util.logging.Level.SEVERE, null, e);
            }
        }

        return super.getOrdinante();
    }

    @Override
    public void setOrdinante(Ordinante ordinante) {
        super.setOrdinante(ordinante);
        this.ordinante_key = ordinante.getKey();
        this.modified = true;
    }

    @Override
    public Proposta getProposta() {
        if (super.getProposta() == null && proposta_key > 0) {
            try {
                Proposta proposta = ((PropostaDAO) dataLayer.getDAO(Proposta.class)).getPropostaByID(proposta_key);
                super.setProposta(proposta);
            } catch (DataException e) {
                Logger.getLogger(RichiestaProxy.class.getName()).log(java.util.logging.Level.SEVERE, null, e);
            }
        }

        return super.getProposta();
    }

    @Override
    public void setProposta(Proposta proposta) {
        super.setProposta(proposta);
        this.proposta_key = proposta.getKey();
        this.modified = true;
    }

    @Override
    public Categoria getCategoria() {
        if (super.getCategoria() == null && categoria_key > 0) {
            try {
                Categoria categoria = ((CategoriaDAO) dataLayer.getDAO(Categoria.class)).getCategoriaByID(categoria_key);
                super.setCategoria(categoria);
            } catch (DataException e) {
                Logger.getLogger(RichiestaProxy.class.getName()).log(java.util.logging.Level.SEVERE, null, e);
            }
        }

        return super.getCategoria();
    }

    @Override
    public void setCategoria(Categoria categoria) {
        super.setCategoria(categoria);
        this.categoria_key = categoria.getKey();
        this.modified = true;
    }

    @Override
    public boolean isModified() {
        return modified;
    }

    @Override
    public void setModified(boolean dirty) {
        this.modified = dirty;
    }

    public void setTecnico_key(int tecnico_key) {
        this.tecnico_key = tecnico_key;
        super.setTecnico(null);
    }

    public void setProposta_key(int proposta_key) {
        this.proposta_key = proposta_key;
        super.setProposta(null);
    }

    public void setOrdinante_key(int ordinante_key) {
        this.ordinante_key = ordinante_key;
        super.setOrdinante(null);
    }

    public void setCategoria_key(int categoria_key) {
        this.categoria_key = categoria_key;
        super.setCategoria(null);
    }
}