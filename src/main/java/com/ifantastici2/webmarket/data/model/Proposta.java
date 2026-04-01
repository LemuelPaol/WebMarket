package com.ifantastici2.webmarket.data.model;

import com.ifantastici2.webmarket.framework.data.DataItem;

public interface Proposta extends DataItem<Integer> {
    String getNomeProduttore();
    String getNomeProdotto();
    long getCodiceProdotto();
    double getPrezzo();
    String getUrl();
    String getNote();
    StatoProposta getStatoProposta();

    void setNomeProduttore(String nomeProduttore);
    void setNomeProdotto(String nomeProdotto);
    void setCodiceProdotto(long codiceProdotto);
    void setPrezzo(double prezzo);
    void setUrl(String url);
    void setNote(String note);
    void setStatoProposta(StatoProposta statoProposta);
}