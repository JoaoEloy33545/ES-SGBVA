package pt.isel.sgbva.domain;

import java.math.BigDecimal;

public class Tarifa {
    private final String idTarifa;
    private final String nome;
    private final BigDecimal precoBase;
    private final String regrasAlteracao;
    private final String regrasCancelamento;
    private final int franquiaBagagemKg;

    public Tarifa(String idTarifa, String nome, BigDecimal precoBase, String regrasAlteracao, String regrasCancelamento, int franquiaBagagemKg) {
        this.idTarifa = idTarifa;
        this.nome = nome;
        this.precoBase = precoBase;
        this.regrasAlteracao = regrasAlteracao;
        this.regrasCancelamento = regrasCancelamento;
        this.franquiaBagagemKg = franquiaBagagemKg;
    }

    public String getIdTarifa() {
        return idTarifa;
    }

    public String getNome() {
        return nome;
    }

    public BigDecimal getPrecoBase() {
        return precoBase;
    }

    public String getRegrasAlteracao() {
        return regrasAlteracao;
    }

    public String getRegrasCancelamento() {
        return regrasCancelamento;
    }

    public int getFranquiaBagagemKg() {
        return franquiaBagagemKg;
    }
}
