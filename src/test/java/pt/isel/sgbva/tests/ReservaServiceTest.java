package pt.isel.sgbva.tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import pt.isel.sgbva.dto.CriteriosPesquisaVoosDTO;
import pt.isel.sgbva.dto.VooDTO;
import pt.isel.sgbva.repository.inmemory.TarifaRepositoryInMemory;
import pt.isel.sgbva.repository.inmemory.VooRepositoryInMemory;
import pt.isel.sgbva.service.ReservaService;

class ReservaServiceTest {

    @Test
    void pesquisarVoosComResultados() {
        ReservaService service = new ReservaService(new VooRepositoryInMemory(), new TarifaRepositoryInMemory());
        CriteriosPesquisaVoosDTO criterios = new CriteriosPesquisaVoosDTO();
        criterios.setOrigem("LIS");
        criterios.setDestino("MAD");
        criterios.setDataIda(LocalDate.now().plusDays(1));
        criterios.setNumPassageiros(1);

        List<VooDTO> resultados = service.pesquisarVoos(criterios);
        assertEquals(1, resultados.size());
    }

    @Test
    void pesquisarVoosSemResultados() {
        ReservaService service = new ReservaService(new VooRepositoryInMemory(), new TarifaRepositoryInMemory());
        CriteriosPesquisaVoosDTO criterios = new CriteriosPesquisaVoosDTO();
        criterios.setOrigem("OPO");
        criterios.setDestino("MAD");
        criterios.setDataIda(LocalDate.now().plusDays(1));
        criterios.setNumPassageiros(1);

        List<VooDTO> resultados = service.pesquisarVoos(criterios);
        assertTrue(resultados.isEmpty());
    }

    @Test
    void pesquisarVoosComDadosInvalidos() {
        ReservaService service = new ReservaService(new VooRepositoryInMemory(), new TarifaRepositoryInMemory());
        CriteriosPesquisaVoosDTO criterios = new CriteriosPesquisaVoosDTO();
        criterios.setOrigem("");
        criterios.setDestino("MAD");
        criterios.setDataIda(LocalDate.now().plusDays(1));
        criterios.setNumPassageiros(1);

        assertThrows(IllegalArgumentException.class, () -> service.pesquisarVoos(criterios));
    }
}
