package com.ifantastici2.webmarket.data.model;

import com.ifantastici2.webmarket.framework.data.DataItem;

public interface Composta extends DataItem<Integer> {
    Richiesta getRichiesta();
    Caratteristica getCaratteristica();
    String getValore();

    void setRichiesta(Richiesta richiesta);
    void setCaratteristica(Caratteristica caratteristica);
    void setValore(String valore);
}