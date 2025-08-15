package Alura.Challenge.ForumHub.domain.topicos;

import Alura.Challenge.ForumHub.domain.Status;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record DadosListagemTopico (Long id, String titulo, String autor, String curso, @JsonFormat(pattern = "dd/MM/yyyy HH:mm") LocalDateTime data, Status status) {

        public DadosListagemTopico(Topico topico) {
            this(topico.getId(), topico.getTitulo(), topico.getAutor(), topico.getCurso(), topico.getData(), topico.getStatus());
        }
}
