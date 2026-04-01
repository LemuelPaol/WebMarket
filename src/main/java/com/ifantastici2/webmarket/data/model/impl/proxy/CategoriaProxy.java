package com.ifantastici2.webmarket.data.model.impl.proxy;

import com.ifantastici2.webmarket.data.DAO.CaratteristicaDAO;
import com.ifantastici2.webmarket.data.model.Caratteristica;
import com.ifantastici2.webmarket.data.model.Richiesta;
import com.ifantastici2.webmarket.data.model.impl.CategoriaImpl;
import com.ifantastici2.webmarket.framework.data.DataException;
import com.ifantastici2.webmarket.framework.data.DataItemProxy;
import com.ifantastici2.webmarket.framework.data.DataLayer;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CategoriaProxy extends CategoriaImpl implements DataItemProxy {
    protected boolean modified;
    protected DataLayer dataLayer;

    public CategoriaProxy(DataLayer d) {
        super();
        this.dataLayer = d;
        this.modified = false;
    }

    @Override
    public void setKey(Integer key) {
        super.setKey(key);
        this.modified = true;
    }

    @Override
    public void setNome(String nome) {
        super.setNome(nome);
        this.modified = true;
    }

    @Override
    public List<Caratteristica> getCaratteristiche() {
        if (super.getCaratteristiche() == null) {
            try {
                super.setCaratteristiche(((CaratteristicaDAO) dataLayer.getDAO(Caratteristica.class)).getCaratteristicheByCategoria(this));
            } catch (DataException ex) {
                Logger.getLogger(CategoriaProxy.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return super.getCaratteristiche();
    }

    @Override
    public void setCaratteristiche(List<Caratteristica> caratteristiche) {
        super.setCaratteristiche(caratteristiche);
        this.modified = true;
    }

    @Override
    public List<Richiesta> getRichieste() {
        // DA IMPLEMENTARE DOPO
        return super.getRichieste();
    }

    @Override
    public void setRichieste(List<Richiesta> richieste) {
        super.setRichieste(richieste);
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
}