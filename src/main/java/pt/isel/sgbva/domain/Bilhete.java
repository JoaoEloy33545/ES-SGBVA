package pt.isel.sgbva.domain;

import java.time.LocalDateTime;

public class Bilhete {
    private final String numero;
    private final String estadoBilhete;
    private final LocalDateTime dataEmissao;
    private final Passageiro passageiro;
    private final Voo voo;
    private final Tarifa tarifa;

    public Bilhete(String numero, String estadoBilhete, LocalDateTime dataEmissao, Passageiro passageiro, Voo voo, Tarifa tarifa) {
        this.numero = numero;
        this.estadoBilhete = estadoBilhete;
        this.dataEmissao = dataEmissao;
        this.passageiro = passageiro;
        this.voo = voo;
        this.tarifa = tarifa;
    }

    public String getNumero() {
        return numero;
    }

    public String getEstadoBilhete() {
        return estadoBilhete;
    }

    public LocalDateTime getDataEmissao() {
        return dataEmissao;
    }

    public Passageiro getPassageiro() {
        return passageiro;
    }

    public Voo getVoo() {
        return voo;
    }

    public Tarifa getTarifa() {
        return tarifa;
    }
}
