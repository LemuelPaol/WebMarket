package com.ifantastici2.webmarket.data.model.impl;

import com.ifantastici2.webmarket.data.model.Proposta;
import com.ifantastici2.webmarket.data.model.StatoProposta;
import com.ifantastici2.webmarket.framework.data.DataItemImpl;

public class PropostaImpl extends DataItemImpl<Integer> implements Proposta {
    private String nomeProduttore;
    private String nomeProdotto;
    private long codiceProdotto;
    private double prezzo;
    private String url;
    private String note;
    private StatoProposta statoProposta;

    public PropostaImpl(){
        super();
        nomeProduttore = "";
        nomeProdotto = "";
        codiceProdotto = 0;
        prezzo = 0.0;
        url = "";
        note = "";
        statoProposta = null;
    }

    @Override
    public String getNomeProduttore() {
        return nomeProduttore;
    }

    @Override
    public String getNomeProdotto() {
        return nomeProdotto;
    }

    @Override
    public long getCodiceProdotto() {
        return codiceProdotto;
    }

    @Override
    public double getPrezzo() {
        return prezzo;
    }

    @Override
    public String getUrl() {
        return url;
    }

    @Override
    public String getNote() {
        return note;
    }

    @Override
    public StatoProposta getStatoProposta() {
        return statoProposta;
    }

    @Override
    public void setNomeProduttore(String nomeProduttore) {
        this.nomeProduttore = nomeProduttore;
    }

    @Override
    public void setNomeProdotto(String nomeProdotto) {
        this.nomeProdotto = nomeProdotto;
    }

    @Override
    public void setCodiceProdotto(long codiceProdotto) {
        this.codiceProdotto = codiceProdotto;
    }

    @Override
    public void setPrezzo(double prezzo) {
        this.prezzo = prezzo;
    }

    @Override
    public void setUrl(String url) {
        this.url = url;
    }

    @Override
    public void setNote(String note) {
        this.note = note;
    }

    @Override
    public void setStatoProposta(StatoProposta statoProposta) {
        this.statoProposta = statoProposta;
    }
}