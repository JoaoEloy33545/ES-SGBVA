package pt.isel.sgbva.service;

import pt.isel.sgbva.dto.CartaoEmbarqueDTO;
import pt.isel.sgbva.dto.ConfirmarLugarRequestDTO;
import pt.isel.sgbva.dto.IniciarCheckinRequestDTO;
import pt.isel.sgbva.dto.IniciarCheckinResponseDTO;

public interface ICheckinService {
    IniciarCheckinResponseDTO iniciarCheckin(IniciarCheckinRequestDTO pedido);
    CartaoEmbarqueDTO confirmarLugar(ConfirmarLugarRequestDTO pedido);
}
