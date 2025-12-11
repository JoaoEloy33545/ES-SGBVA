package pt.isel.sgbva.repository;

import java.util.List;
import pt.isel.sgbva.domain.Lugar;
import pt.isel.sgbva.domain.Voo;

public interface ILugarRepository {
    List<Lugar> obterLugaresDisponiveis(Voo voo);
    void reservarLugar(Voo voo, String idLugar);
}
