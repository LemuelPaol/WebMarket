package com.ifantastici2.webmarket.data.model.impl;

import com.ifantastici2.webmarket.data.model.Caratteristica;
import com.ifantastici2.webmarket.data.model.Composta;
import com.ifantastici2.webmarket.data.model.Richiesta;
import com.ifantastici2.webmarket.framework.data.DataItemImpl;

public class CompostaImpl extends DataItemImpl<Integer> implements Composta {
    private Richiesta richiesta;
    private Caratteristica caratteristica;
    private String valore;

    public CompostaImpl() {
        super();
        richiesta = null;
        caratteristica = null;
        valore = "";
    }

    @Override
    public Richiesta getRichiesta() {
        return richiesta;
    }

    @Override
    public Caratteristica getCaratteristica() {
        return caratteristica;
    }

    @Override
    public String getValore() {
        return valore;
    }

    @Override
    public void setRichiesta(Richiesta richiesta) {
        this.richiesta = richiesta;
    }

    @Override
    public void setCaratteristica(Caratteristica caratteristica) {
        this.caratteristica = caratteristica;
    }

    @Override
    public void setValore(String valore) {
        this.valore = valore;
    }
}