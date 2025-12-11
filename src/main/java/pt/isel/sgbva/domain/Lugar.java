package pt.isel.sgbva.domain;

public class Lugar {
    private final String id;
    private final String fila;
    private final String assento;
    private final String classe;
    private boolean reservado;

    public Lugar(String id, String fila, String assento, String classe, boolean reservado) {
        this.id = id;
        this.fila = fila;
        this.assento = assento;
        this.classe = classe;
        this.reservado = reservado;
    }

    public String getId() {
        return id;
    }

    public String getFila() {
        return fila;
    }

    public String getAssento() {
        return assento;
    }

    public String getClasse() {
        return classe;
    }

    public boolean isReservado() {
        return reservado;
    }

    public void reservar() {
        this.reservado = true;
    }
}
