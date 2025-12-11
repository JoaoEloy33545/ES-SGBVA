package pt.isel.sgbva.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class CheckIn {
    private final UUID id;
    private final LocalDateTime dataHora;
    private final String canal;
    private final LocalDateTime janelaInicio;
    private final LocalDateTime janelaFim;
    private final Bilhete bilhete;
    private final Lugar lugar;

    public CheckIn(UUID id, LocalDateTime dataHora, String canal, LocalDateTime janelaInicio, LocalDateTime janelaFim, Bilhete bilhete, Lugar lugar) {
        this.id = id;
        this.dataHora = dataHora;
        this.canal = canal;
        this.janelaInicio = janelaInicio;
        this.janelaFim = janelaFim;
        this.bilhete = bilhete;
        this.lugar = lugar;
    }

    public UUID getId() {
        return id;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public String getCanal() {
        return canal;
    }

    public LocalDateTime getJanelaInicio() {
        return janelaInicio;
    }

    public LocalDateTime getJanelaFim() {
        return janelaFim;
    }

    public Bilhete getBilhete() {
        return bilhete;
    }

    public Lugar getLugar() {
        return lugar;
    }
}
