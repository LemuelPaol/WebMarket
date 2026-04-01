package com.ifantastici2.webmarket.data.model;

import com.ifantastici2.webmarket.framework.data.DataItem;

public interface Caratteristica extends DataItem<Integer> {
    String getNome();
    Categoria getCategoria();

    void setNome(String nome);
    void setCategoria(Categoria categoria);
}