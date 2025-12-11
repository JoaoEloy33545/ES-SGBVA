package pt.isel.sgbva.repository;

import pt.isel.sgbva.domain.CartaoEmbarque;
import pt.isel.sgbva.domain.CheckIn;

public interface ICartaoEmbarqueRepository {
    CartaoEmbarque gerarCartao(CheckIn checkIn);
}
