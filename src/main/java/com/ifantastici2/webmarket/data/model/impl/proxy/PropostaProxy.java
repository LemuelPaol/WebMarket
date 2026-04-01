package com.ifantastici2.webmarket.data.model.impl.proxy;

import com.ifantastici2.webmarket.data.model.StatoProposta;
import com.ifantastici2.webmarket.data.model.impl.PropostaImpl;
import com.ifantastici2.webmarket.framework.data.DataItemProxy;
import com.ifantastici2.webmarket.framework.data.DataLayer;

public class PropostaProxy extends PropostaImpl implements DataItemProxy {
    protected boolean modified;
    protected DataLayer dataLayer;

    public PropostaProxy(DataLayer d) {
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
    public void setNomeProduttore(String nomeProduttore) {
        super.setNomeProduttore(nomeProduttore);
        this.modified = true;
    }

    @Override
    public void setNomeProdotto(String nomeProdotto) {
        super.setNomeProdotto(nomeProdotto);
        this.modified = true;
    }

    @Override
    public void setCodiceProdotto(long codiceProdotto) {
        super.setCodiceProdotto(codiceProdotto);
        this.modified = true;
    }

    @Override
    public void setPrezzo(double prezzo) {
        super.setPrezzo(prezzo);
        this.modified = true;
    }

    @Override
    public void setUrl(String url) {
        super.setUrl(url);
        this.modified = true;
    }

    @Override
    public void setNote(String note) {
        super.setNote(note);
        this.modified = true;
    }

    @Override
    public void setStatoProposta(StatoProposta statoProposta) {
        super.setStatoProposta(statoProposta);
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