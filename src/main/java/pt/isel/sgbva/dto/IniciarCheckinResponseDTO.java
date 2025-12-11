package pt.isel.sgbva.dto;

import java.util.List;

public class IniciarCheckinResponseDTO {
    private String numeroBilhete;
    private String idVoo;
    private String origem;
    private String destino;
    private String partidaUTC;
    private List<String> lugaresDisponiveis;

    public IniciarCheckinResponseDTO(String numeroBilhete, String idVoo, String origem, String destino, String partidaUTC, List<String> lugaresDisponiveis) {
        this.numeroBilhete = numeroBilhete;
        this.idVoo = idVoo;
        this.origem = origem;
        this.destino = destino;
        this.partidaUTC = partidaUTC;
        this.lugaresDisponiveis = lugaresDisponiveis;
    }

    public String getNumeroBilhete() {
        return numeroBilhete;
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

    public List<String> getLugaresDisponiveis() {
        return lugaresDisponiveis;
    }
}
