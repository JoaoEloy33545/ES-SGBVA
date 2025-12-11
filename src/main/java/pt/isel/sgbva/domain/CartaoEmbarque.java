package pt.isel.sgbva.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public class CartaoEmbarque {
    private final UUID id;
    private final String qrCode;
    private final String grupoEmbarque;
    private final LocalDateTime horaFechoGate;
    private final CheckIn checkIn;

    public CartaoEmbarque(UUID id, String qrCode, String grupoEmbarque, LocalDateTime horaFechoGate, CheckIn checkIn) {
        this.id = id;
        this.qrCode = qrCode;
        this.grupoEmbarque = grupoEmbarque;
        this.horaFechoGate = horaFechoGate;
        this.checkIn = checkIn;
    }

    public UUID getId() {
        return id;
    }

    public String getQrCode() {
        return qrCode;
    }

    public String getGrupoEmbarque() {
        return grupoEmbarque;
    }

    public LocalDateTime getHoraFechoGate() {
        return horaFechoGate;
    }

    public CheckIn getCheckIn() {
        return checkIn;
    }
}
