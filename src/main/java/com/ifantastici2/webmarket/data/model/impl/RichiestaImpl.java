package com.ifantastici2.webmarket.data.model.impl;

import com.ifantastici2.webmarket.data.model.*;
import com.ifantastici2.webmarket.framework.data.DataItemImpl;
import java.time.LocalDateTime;

public class RichiestaImpl extends DataItemImpl<Integer> implements Richiesta {
    private LocalDateTime dataOra;
    private StatoRichiesta statoRichiesta;
    private String note;
    private Tecnico tecnico;
    private Ordinante ordinante;
    private Proposta proposta;
    private Categoria categoria;

    public RichiestaImpl() {
        super();
        dataOra = null;
        statoRichiesta = null;
        note = "";
        tecnico = null;
        ordinante = null;
        proposta = null;
        categoria = null;
    }

    @Override
    public LocalDateTime getDataOra() {
        return dataOra;
    }

    @Override
    public StatoRichiesta getStatoRichiesta() {
        return statoRichiesta;
    }

    @Override
    public String getNote() {
        return note;
    }

    @Override
    public Tecnico getTecnico() {
        return tecnico;
    }

    @Override
    public Ordinante getOrdinante() {
        return ordinante;
    }

    @Override
    public Proposta getProposta() {
        return proposta;
    }

    @Override
    public Categoria getCategoria() {
        return categoria;
    }

    @Override
    public void setDataOra(LocalDateTime dataOra) {
        this.dataOra = dataOra;
    }

    @Override
    public void setStatoRichiesta(StatoRichiesta statoRichiesta) {
        this.statoRichiesta = statoRichiesta;
    }

    @Override
    public void setNote(String note) {
        this.note = note;
    }

    @Override
    public void setTecnico(Tecnico tecnico) {
        this.tecnico = tecnico;
    }

    @Override
    public void setOrdinante(Ordinante ordinante) {
        this.ordinante = ordinante;
    }

    @Override
    public void setProposta(Proposta proposta) {
        this.proposta = proposta;
    }

    @Override
    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}
