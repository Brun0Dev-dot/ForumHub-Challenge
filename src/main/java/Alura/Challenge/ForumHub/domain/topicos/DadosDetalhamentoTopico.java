package Alura.Challenge.ForumHub.domain.topicos;

import Alura.Challenge.ForumHub.domain.Status;
import Alura.Challenge.ForumHub.domain.respostas.DadosDetalhamentoResposta;
import Alura.Challenge.ForumHub.domain.respostas.Resposta;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;
import java.util.List;

public record DadosDetalhamentoTopico (Long id, String titulo, String mensagem, String autor, String curso, @JsonFormat(pattern = "dd/MM/yyyy HH:mm") LocalDateTime data, Status status, List<Resposta> respostas) {
    public DadosDetalhamentoTopico(Topico topico) {
        this(topico.getId(), topico.getTitulo(), topico.getMensagem(), topico.getAutor(), topico.getCurso(), topico.getData(), topico.getStatus(), topico.getRespostas());
    }
}

