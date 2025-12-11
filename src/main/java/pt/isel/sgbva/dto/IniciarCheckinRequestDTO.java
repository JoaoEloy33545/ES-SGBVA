package pt.isel.sgbva.dto;

public class IniciarCheckinRequestDTO {
    private String numReserva;
    private String identificacao;

    public String getNumReserva() {
        return numReserva;
    }

    public void setNumReserva(String numReserva) {
        this.numReserva = numReserva;
    }

    public String getIdentificacao() {
        return identificacao;
    }

    public void setIdentificacao(String identificacao) {
        this.identificacao = identificacao;
    }
}
