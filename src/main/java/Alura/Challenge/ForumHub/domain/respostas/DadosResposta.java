package Alura.Challenge.ForumHub.domain.respostas;

import Alura.Challenge.ForumHub.domain.topicos.Topico;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


public record DadosResposta (
        @NotBlank
        String mensagem,
        @NotBlank
        String autor)
{}
