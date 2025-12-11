package pt.isel.sgbva.api;

import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pt.isel.sgbva.dto.CriteriosPesquisaVoosDTO;
import pt.isel.sgbva.dto.VooDTO;
import pt.isel.sgbva.service.IReservaService;

@RestController
public class ReservaController {

    private final IReservaService reservaService;

    public ReservaController(IReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @GetMapping("/api/voos")
    public List<VooDTO> pesquisarVoos(
        @RequestParam(name = "origem") String origem,
        @RequestParam(name = "destino") String destino,
        @RequestParam(name = "dataIda") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataIda,
        @RequestParam(name = "dataVolta", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dataVolta,
        @RequestParam(name = "numPassageiros") int numPassageiros
    ) {
        CriteriosPesquisaVoosDTO criterios = new CriteriosPesquisaVoosDTO();
        criterios.setOrigem(origem);
        criterios.setDestino(destino);
        criterios.setDataIda(dataIda);
        criterios.setDataVolta(dataVolta);
        criterios.setNumPassageiros(numPassageiros);
        return reservaService.pesquisarVoos(criterios);
    }
}
