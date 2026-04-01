package com.ifantastici2.webmarket.data.model;

public enum StatoProposta {
    PROPOSTA_ACCETTATA("Proposta accettata"),
    PROPOSTA_RIFIUTATA_NON_CONFORME("Proposta rifiutata (prodotto non conforme)"),
    PROPOSTA_RIFIUTATA_NON_DESIDERATO("Proposta rifiutata (prodotto non desiderato)"),
    PROPOSTA_RIFIUTATA_COSTOSO("Proposta rifiutata (prodotto costoso)"),
    IN_ATTESA("In attesa di conferma");

    private String statoProposta;

    private StatoProposta(String statoProposta) {
        this.statoProposta = statoProposta;
    }

    public String getStatoProposta() {
        return statoProposta;
    }
}