package com.ifantastici2.webmarket.data.model.impl;

import com.ifantastici2.webmarket.data.model.Caratteristica;
import com.ifantastici2.webmarket.data.model.Categoria;
import com.ifantastici2.webmarket.data.model.Richiesta;
import com.ifantastici2.webmarket.framework.data.DataItemImpl;
import java.util.List;

public class CategoriaImpl extends DataItemImpl<Integer> implements Categoria {
    private String nome;
    private List<Caratteristica> caratteristiche;
    private List<Richiesta> richieste;

    public CategoriaImpl() {
        super();
        caratteristiche = null;
        richieste = null;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public List<Caratteristica> getCaratteristiche() {
        return caratteristiche;
    }

    @Override
    public List<Richiesta> getRichieste() {
        return richieste;
    }

    @Override
    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public void setCaratteristiche(List<Caratteristica> caratteristiche) {
        this.caratteristiche = caratteristiche;
    }

    @Override
    public void setRichieste(List<Richiesta> richieste) {
        this.richieste = richieste;
    }
}