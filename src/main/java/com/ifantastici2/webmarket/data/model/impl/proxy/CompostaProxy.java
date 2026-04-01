package com.ifantastici2.webmarket.data.model.impl.proxy;

import com.ifantastici2.webmarket.data.DAO.CaratteristicaDAO;
import com.ifantastici2.webmarket.data.DAO.RichiestaDAO;
import com.ifantastici2.webmarket.data.model.Caratteristica;
import com.ifantastici2.webmarket.data.model.Richiesta;
import com.ifantastici2.webmarket.data.model.impl.CompostaImpl;
import com.ifantastici2.webmarket.framework.data.DataException;
import com.ifantastici2.webmarket.framework.data.DataItemProxy;
import com.ifantastici2.webmarket.framework.data.DataLayer;
import java.util.logging.Logger;

public class CompostaProxy extends CompostaImpl implements DataItemProxy {
    protected boolean modified;
    protected DataLayer dataLayer;
    protected int richiesta_key = 0;
    protected int caratteristica_key = 0;

    public CompostaProxy(DataLayer d) {
        super();
        this.dataLayer = d;
        this.modified = false;
        this.richiesta_key = 0;
        this.caratteristica_key = 0;
    }

    @Override
    public void setKey(Integer key) {
        super.setKey(key);
        this.modified = true;
    }

    @Override
    public Richiesta getRichiesta() {
        if (super.getRichiesta() == null && richiesta_key > 0) {
            try {
                Richiesta richiesta = ((RichiestaDAO) dataLayer.getDAO(Richiesta.class)).getRichiestaByID(richiesta_key);
                super.setRichiesta(richiesta);
            } catch (DataException e) {
                Logger.getLogger(CompostaProxy.class.getName()).log(java.util.logging.Level.SEVERE, null, e);
            }
        }

        return super.getRichiesta();
    }

    @Override
    public void setRichiesta(Richiesta richiesta) {
        super.setRichiesta(richiesta);
        this.richiesta_key = richiesta.getKey();
        this.modified = true;
    }

    @Override
    public Caratteristica getCaratteristica() {
        if (super.getCaratteristica() == null && caratteristica_key > 0) {
            try {
                Caratteristica caratteristica = ((CaratteristicaDAO) dataLayer.getDAO(Caratteristica.class)).getCaratteristicaByID(caratteristica_key);
                super.setCaratteristica(caratteristica);
            } catch (DataException e) {
                Logger.getLogger(CompostaProxy.class.getName()).log(java.util.logging.Level.SEVERE, null, e);
            }
        }

        return super.getCaratteristica();
    }

    @Override
    public void setCaratteristica(Caratteristica caratteristica) {
        super.setCaratteristica(caratteristica);
        this.caratteristica_key = caratteristica.getKey();
        this.modified = true;
    }

    @Override
    public void setValore(String valore) {
        super.setValore(valore);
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

    public void setRichiesta_key(int richiesta_key) {
        this.richiesta_key = richiesta_key;
        super.setRichiesta(null);
    }

    public void setCaratteristica_key(int caratteristica_key) {
        this.caratteristica_key = caratteristica_key;
        super.setCaratteristica(null);
    }
}