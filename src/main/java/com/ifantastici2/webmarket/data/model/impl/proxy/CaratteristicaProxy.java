package com.ifantastici2.webmarket.data.model.impl.proxy;

import com.ifantastici2.webmarket.data.DAO.CategoriaDAO;
import com.ifantastici2.webmarket.data.model.Categoria;
import com.ifantastici2.webmarket.data.model.impl.CaratteristicaImpl;
import com.ifantastici2.webmarket.framework.data.DataException;
import com.ifantastici2.webmarket.framework.data.DataItemProxy;
import com.ifantastici2.webmarket.framework.data.DataLayer;
import java.util.logging.Logger;

public class CaratteristicaProxy extends CaratteristicaImpl implements DataItemProxy {
    protected boolean modified;
    protected DataLayer dataLayer;
    protected int categoria_key = 0;

    public CaratteristicaProxy(DataLayer d) {
        super();
        this.dataLayer = d;
        this.modified = false;
        this.categoria_key = 0;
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
    public Categoria getCategoria() {
        if (super.getCategoria() == null && categoria_key > 0) {
            try {
                Categoria categoria = ((CategoriaDAO) dataLayer.getDAO(Categoria.class)).getCategoriaByID(categoria_key);
                super.setCategoria(categoria);
            } catch (DataException e) {
                Logger.getLogger(CaratteristicaProxy.class.getName()).log(java.util.logging.Level.SEVERE, null, e);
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

    public void setCategoria_key(int categoria_key) {
        this.categoria_key = categoria_key;
        super.setCategoria(null);
    }
}