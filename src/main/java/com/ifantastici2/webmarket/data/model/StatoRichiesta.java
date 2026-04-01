package com.ifantastici2.webmarket.data.model;

public enum StatoRichiesta {
    NON_ASSEGNATA("Non assegnata"),
    IN_ATTESA("In attesa di risposta"),
    PROPOSTA_RICEVUTA("Proposta ricevuta"),
    ORDINATO("Ordinato"),
    RICHIESTA_ACCETTATA("Accettata"),
    RICHIESTA_RIFIUTATA_NON_CONFORME("Rifiutata (prodotto non conforme)"),
    RICHIESTA_RIFIUTATA_DANNEGGIATO("Rifiutata (prodotto danneggiato)"),
    RICHIESTA_RIFIUTATA_SCATOLA_APERTA("Rifiutata (scatola aperta)");

    private String statoRichiesta;

    private StatoRichiesta(String statoRichiesta) {
        this.statoRichiesta = statoRichiesta;
    }

    public String getStatoRichiesta() {
        return statoRichiesta;
    }
}