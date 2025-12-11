package pt.isel.sgbva.dto;

public class CartaoEmbarqueDTO {
    private String idCartao;
    private String qrCode;
    private String idVoo;
    private String origem;
    private String destino;
    private String partidaUTC;
    private String lugar;
    private String grupoEmbarque;
    private String horaFechoGate;

    public CartaoEmbarqueDTO(String idCartao, String qrCode, String idVoo, String origem, String destino, String partidaUTC, String lugar, String grupoEmbarque, String horaFechoGate) {
        this.idCartao = idCartao;
        this.qrCode = qrCode;
        this.idVoo = idVoo;
        this.origem = origem;
        this.destino = destino;
        this.partidaUTC = partidaUTC;
        this.lugar = lugar;
        this.grupoEmbarque = grupoEmbarque;
        this.horaFechoGate = horaFechoGate;
    }

    public String getIdCartao() {
        return idCartao;
    }

    public String getQrCode() {
        return qrCode;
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

    public String getLugar() {
        return lugar;
    }

    public String getGrupoEmbarque() {
        return grupoEmbarque;
    }

    public String getHoraFechoGate() {
        return horaFechoGate;
    }
}
