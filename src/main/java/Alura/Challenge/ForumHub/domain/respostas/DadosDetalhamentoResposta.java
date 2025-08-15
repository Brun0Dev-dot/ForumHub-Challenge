package Alura.Challenge.ForumHub.domain.respostas;

import Alura.Challenge.ForumHub.domain.Status;
import Alura.Challenge.ForumHub.domain.topicos.Topico;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record DadosDetalhamentoResposta (Long id, String topico, String mensagem, String autor, @JsonFormat(pattern = "dd/MM/yyyy HH:mm") LocalDateTime dataCriacao){
    public DadosDetalhamentoResposta(Resposta resposta) {
        this(resposta.getId(), resposta.getTopico().getTitulo(), resposta.getMensagem(), resposta.getAutor(), resposta.getDataCriacao());
    }
}
