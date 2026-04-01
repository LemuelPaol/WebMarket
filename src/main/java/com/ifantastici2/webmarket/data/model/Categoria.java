package com.ifantastici2.webmarket.data.model;

import com.ifantastici2.webmarket.framework.data.DataItem;
import java.util.List;

public interface Categoria extends DataItem<Integer> {
    String getNome();
    List<Caratteristica> getCaratteristiche();
    List<Richiesta> getRichieste();

    void setNome(String nome);
    void setCaratteristiche(List<Caratteristica> caratteristiche);
    void setRichieste(List<Richiesta> richieste);
}