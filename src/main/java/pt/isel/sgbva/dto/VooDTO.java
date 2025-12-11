package pt.isel.sgbva.dto;

import java.math.BigDecimal;

public class VooDTO {
    private String idVoo;
    private String origem;
    private String destino;
    private String partidaUTC;
    private String chegadaUTC;
    private BigDecimal precoTotal;

    public VooDTO() {
    }

    public VooDTO(String idVoo, String origem, String destino, String partidaUTC, String chegadaUTC, BigDecimal precoTotal) {
        this.idVoo = idVoo;
        this.origem = origem;
        this.destino = destino;
        this.partidaUTC = partidaUTC;
        this.chegadaUTC = chegadaUTC;
        this.precoTotal = precoTotal;
    }

    public String getIdVoo() {
        return idVoo;
    }

    public String getOrigem() {
        return origem;
    }

    public String getDestino() {
        return destino;
    }

    public String getPartidaUTC() {
        return partidaUTC;
    }

    public String getChegadaUTC() {
        return chegadaUTC;
    }

    public BigDecimal getPrecoTotal() {
        return precoTotal;
    }
}
