package pt.isel.sgbva.service;

import java.util.List;
import pt.isel.sgbva.dto.CriteriosPesquisaVoosDTO;
import pt.isel.sgbva.dto.VooDTO;

public interface IReservaService {
    List<VooDTO> pesquisarVoos(CriteriosPesquisaVoosDTO criterios);
}
