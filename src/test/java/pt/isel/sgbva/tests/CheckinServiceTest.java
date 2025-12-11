package pt.isel.sgbva.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import pt.isel.sgbva.domain.Bilhete;
import pt.isel.sgbva.domain.Passageiro;
import pt.isel.sgbva.domain.Tarifa;
import pt.isel.sgbva.domain.Voo;
import pt.isel.sgbva.dto.CartaoEmbarqueDTO;
import pt.isel.sgbva.dto.ConfirmarLugarRequestDTO;
import pt.isel.sgbva.dto.IniciarCheckinRequestDTO;
import pt.isel.sgbva.dto.IniciarCheckinResponseDTO;
import pt.isel.sgbva.repository.IBilheteRepository;
import pt.isel.sgbva.repository.inmemory.CartaoEmbarqueRepositoryInMemory;
import pt.isel.sgbva.repository.inmemory.CheckInRepositoryInMemory;
import pt.isel.sgbva.repository.inmemory.LugarRepositoryInMemory;
import pt.isel.sgbva.service.CheckinService;

class CheckinServiceTest {

    private IBilheteRepository criarRepositorioBilhetes(Voo voo) {
        Passageiro passageiro = new Passageiro(java.util.UUID.randomUUID(), "Ana Silva", LocalDate.of(1990, 5, 12), "ana@example.com", "912345678", "ABC12345");
        Tarifa tarifa = new Tarifa("T1", "Smart", java.math.BigDecimal.valueOf(120), "Alteração com taxa", "Sem reembolso", 10);
        Bilhete bilhete = new Bilhete("RES123", "ATIVO", LocalDateTime.now().minusDays(1), passageiro, voo, tarifa);
        return (numReserva, identificacao) -> Optional.ofNullable("RES123".equals(numReserva) && "ABC12345".equals(identificacao) ? bilhete : null);
    }

    @Test
    void checkinElegivelDevolveLugaresECartao() {
        Voo voo = new Voo("TP123", "LIS", "MAD", LocalDateTime.now().plusHours(5), LocalDateTime.now().plusHours(6), "ATIVO");
        CheckinService service = new CheckinService(
            criarRepositorioBilhetes(voo),
            new LugarRepositoryInMemory(),
            new CheckInRepositoryInMemory(),
            new CartaoEmbarqueRepositoryInMemory()
        );

        IniciarCheckinRequestDTO pedido = new IniciarCheckinRequestDTO();
        pedido.setNumReserva("RES123");
        pedido.setIdentificacao("ABC12345");
        IniciarCheckinResponseDTO resposta = service.iniciarCheckin(pedido);

        assertEquals("TP123", resposta.getIdVoo());
        assertNotNull(resposta.getLugaresDisponiveis());

        ConfirmarLugarRequestDTO confirmar = new ConfirmarLugarRequestDTO();
        confirmar.setNumReserva("RES123");
        confirmar.setIdentificacao("ABC12345");
        confirmar.setIdLugar("12A");
        CartaoEmbarqueDTO cartao = service.confirmarLugar(confirmar);
        assertEquals("TP123", cartao.getIdVoo());
        assertEquals("12A", cartao.getLugar());
    }

    @Test
    void checkinComVooCanceladoLancaErro() {
        Voo voo = new Voo("TP999", "LIS", "PAR", LocalDateTime.now().plusHours(5), LocalDateTime.now().plusHours(6), "CANCELADO");
        CheckinService service = new CheckinService(
            criarRepositorioBilhetes(voo),
            new LugarRepositoryInMemory(),
            new CheckInRepositoryInMemory(),
            new CartaoEmbarqueRepositoryInMemory()
        );

        IniciarCheckinRequestDTO pedido = new IniciarCheckinRequestDTO();
        pedido.setNumReserva("RES123");
        pedido.setIdentificacao("ABC12345");

        IllegalStateException ex = assertThrows(IllegalStateException.class, () -> service.iniciarCheckin(pedido));
        assertEquals("VOO_CANCELADO", ex.getMessage());
    }

    @Test
    void checkinForaDaJanelaLancaErro() {
        Voo voo = new Voo("TP321", "LIS", "MAD", LocalDateTime.now().plusDays(5), LocalDateTime.now().plusDays(5).plusHours(2), "ATIVO");
        CheckinService service = new CheckinService(
            criarRepositorioBilhetes(voo),
            new LugarRepositoryInMemory(),
            new CheckInRepositoryInMemory(),
            new CartaoEmbarqueRepositoryInMemory()
        );

        IniciarCheckinRequestDTO pedido = new IniciarCheckinRequestDTO();
        pedido.setNumReserva("RES123");
        pedido.setIdentificacao("ABC12345");

        IllegalStateException ex = assertThrows(IllegalStateException.class, () -> service.iniciarCheckin(pedido));
        assertEquals("FORA_JANELA", ex.getMessage());
    }
}
