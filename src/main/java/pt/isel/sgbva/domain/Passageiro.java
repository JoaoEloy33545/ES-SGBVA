package pt.isel.sgbva.domain;

import java.time.LocalDate;
import java.util.UUID;

public class Passageiro {
    private final UUID id;
    private final String nome;
    private final LocalDate dataNascimento;
    private final String email;
    private final String telefone;
    private final String docIdentificacao;

    public Passageiro(UUID id, String nome, LocalDate dataNascimento, String email, String telefone, String docIdentificacao) {
        this.id = id;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.email = email;
        this.telefone = telefone;
        this.docIdentificacao = docIdentificacao;
    }

    public UUID getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getDocIdentificacao() {
        return docIdentificacao;
    }
}
