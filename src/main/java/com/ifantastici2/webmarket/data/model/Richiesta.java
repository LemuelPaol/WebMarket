package com.ifantastici2.webmarket.data.model;

import com.ifantastici2.webmarket.framework.data.DataItem;
import java.time.LocalDateTime;

public interface Richiesta extends DataItem<Integer> {
    LocalDateTime getDataOra();
    StatoRichiesta getStatoRichiesta();
    String getNote();
    Tecnico getTecnico();
    Ordinante getOrdinante();
    Proposta getProposta();
    Categoria getCategoria();

    void setDataOra(LocalDateTime dataOra);
    void setStatoRichiesta(StatoRichiesta statoRichiesta);
    void setNote(String note);
    void setTecnico(Tecnico tecnico);
    void setOrdinante(Ordinante ordinante);
    void setProposta(Proposta proposta);
    void setCategoria(Categoria categoria);
}