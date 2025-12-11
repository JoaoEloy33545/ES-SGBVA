package pt.isel.sgbva.domain;

import java.time.LocalDateTime;

public class Voo {
    private final String idVoo;
    private final String origem;
    private final String destino;
    private final LocalDateTime partidaUTC;
    private final LocalDateTime chegadaUTC;
    private final String estado;

    public Voo(String idVoo, String origem, String destino, LocalDateTime partidaUTC, LocalDateTime chegadaUTC, String estado) {
        this.idVoo = idVoo;
        this.origem = origem;
        this.destino = destino;
        this.partidaUTC = partidaUTC;
        this.chegadaUTC = chegadaUTC;
        this.estado = estado;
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

    public LocalDateTime getPartidaUTC() {
        return partidaUTC;
    }

    public LocalDateTime getChegadaUTC() {
        return chegadaUTC;
    }

    public String getEstado() {
        return estado;
    }
}
