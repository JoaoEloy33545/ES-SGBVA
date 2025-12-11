package pt.isel.sgbva.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import pt.isel.sgbva.domain.Bilhete;
import pt.isel.sgbva.domain.CartaoEmbarque;
import pt.isel.sgbva.domain.CheckIn;
import pt.isel.sgbva.domain.Lugar;
import pt.isel.sgbva.domain.Voo;
import pt.isel.sgbva.dto.CartaoEmbarqueDTO;
import pt.isel.sgbva.dto.ConfirmarLugarRequestDTO;
import pt.isel.sgbva.dto.IniciarCheckinRequestDTO;
import pt.isel.sgbva.dto.IniciarCheckinResponseDTO;
import pt.isel.sgbva.repository.IBilheteRepository;
import pt.isel.sgbva.repository.ICartaoEmbarqueRepository;
import pt.isel.sgbva.repository.ICheckInRepository;
import pt.isel.sgbva.repository.ILugarRepository;

@Service
public class CheckinService implements ICheckinService {

    private final IBilheteRepository bilheteRepository;
    private final ILugarRepository lugarRepository;
    private final ICheckInRepository checkInRepository;
    private final ICartaoEmbarqueRepository cartaoEmbarqueRepository;
    private final DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE_TIME;

    public CheckinService(
        IBilheteRepository bilheteRepository,
        ILugarRepository lugarRepository,
        ICheckInRepository checkInRepository,
        ICartaoEmbarqueRepository cartaoEmbarqueRepository
    ) {
        this.bilheteRepository = Objects.requireNonNull(bilheteRepository);
        this.lugarRepository = Objects.requireNonNull(lugarRepository);
        this.checkInRepository = Objects.requireNonNull(checkInRepository);
        this.cartaoEmbarqueRepository = Objects.requireNonNull(cartaoEmbarqueRepository);
    }

    @Override
    public IniciarCheckinResponseDTO iniciarCheckin(IniciarCheckinRequestDTO pedido) {
        Bilhete bilhete = obterBilheteElegivel(pedido.getNumReserva(), pedido.getIdentificacao());
        List<String> lugaresIds = lugarRepository.obterLugaresDisponiveis(bilhete.getVoo()).stream()
            .filter(l -> !l.isReservado())
            .map(Lugar::getId)
            .collect(Collectors.toList());

        Voo voo = bilhete.getVoo();
        return new IniciarCheckinResponseDTO(
            bilhete.getNumero(),
            voo.getIdVoo(),
            voo.getOrigem(),
            voo.getDestino(),
            voo.getPartidaUTC().format(formatter),
            lugaresIds
        );
    }

    @Override
    public CartaoEmbarqueDTO confirmarLugar(ConfirmarLugarRequestDTO pedido) {
        Bilhete bilhete = obterBilheteElegivel(pedido.getNumReserva(), pedido.getIdentificacao());
        lugarRepository.reservarLugar(bilhete.getVoo(), pedido.getIdLugar());
        Lugar lugar = new Lugar(pedido.getIdLugar(), pedido.getIdLugar().substring(0, pedido.getIdLugar().length() - 1), pedido.getIdLugar().substring(pedido.getIdLugar().length() - 1), "ECONOMICA", true);
        CheckIn checkIn = checkInRepository.registarCheckIn(bilhete, lugar);
        CartaoEmbarque cartao = cartaoEmbarqueRepository.gerarCartao(checkIn);
        Voo voo = bilhete.getVoo();
        return new CartaoEmbarqueDTO(
            cartao.getId().toString(),
            cartao.getQrCode(),
            voo.getIdVoo(),
            voo.getOrigem(),
            voo.getDestino(),
            voo.getPartidaUTC().format(formatter),
            lugar.getId(),
            cartao.getGrupoEmbarque(),
            cartao.getHoraFechoGate().format(formatter)
        );
    }

    private Bilhete obterBilheteElegivel(String numReserva, String identificacao) {
        Bilhete bilhete = bilheteRepository.obterPorNumeroReservaEIdentificacao(numReserva, identificacao)
            .orElseThrow(() -> new IllegalArgumentException("Reserva não encontrada."));
        if (!"ATIVO".equalsIgnoreCase(bilhete.getEstadoBilhete())) {
            throw new IllegalStateException("Bilhete não está ativo.");
        }

        Voo voo = bilhete.getVoo();
        if ("CANCELADO".equalsIgnoreCase(voo.getEstado())) {
            throw new IllegalStateException("VOO_CANCELADO");
        }

        LocalDateTime agora = LocalDateTime.now();
        LocalDateTime janelaInicio = voo.getPartidaUTC().minusHours(36);
        LocalDateTime janelaFim = voo.getPartidaUTC().minusHours(1);
        if (agora.isBefore(janelaInicio) || agora.isAfter(janelaFim)) {
            throw new IllegalStateException("FORA_JANELA");
        }
        return bilhete;
    }
}
