package Alura.Challenge.ForumHub.controller;

import Alura.Challenge.ForumHub.domain.Status;
import jakarta.validation.constraints.NotNull;

public record DadosAtualizacaoTopico (
        @NotNull
        Long id,
        String titulo,
        String mensagem,
        String status) {
}
