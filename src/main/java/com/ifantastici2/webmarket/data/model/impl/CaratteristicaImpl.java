package com.ifantastici2.webmarket.data.model.impl;

import com.ifantastici2.webmarket.data.model.Caratteristica;
import com.ifantastici2.webmarket.data.model.Categoria;
import com.ifantastici2.webmarket.framework.data.DataItemImpl;

public class CaratteristicaImpl extends DataItemImpl<Integer> implements Caratteristica {
    private String nome;
    private Categoria categoria;

    public CaratteristicaImpl() {
        super();
        nome = "";
        categoria = null;
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public Categoria getCategoria() {
        return categoria;
    }

    @Override
    public void setNome(String nome) {
        this.nome = nome;
    }

    @Override
    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}