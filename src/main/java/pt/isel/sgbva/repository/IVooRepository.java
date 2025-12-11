package pt.isel.sgbva.repository;

import java.util.List;
import pt.isel.sgbva.domain.Voo;
import pt.isel.sgbva.dto.CriteriosPesquisaVoosDTO;

public interface IVooRepository {
    List<Voo> obterVoosDisponiveis(CriteriosPesquisaVoosDTO criterios);
}
