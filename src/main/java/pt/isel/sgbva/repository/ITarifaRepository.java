package pt.isel.sgbva.repository;

import pt.isel.sgbva.domain.Tarifa;
import pt.isel.sgbva.domain.Voo;

public interface ITarifaRepository {
    Tarifa obterTarifaPorVoo(Voo voo);
}
