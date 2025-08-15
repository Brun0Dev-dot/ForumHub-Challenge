package Alura.Challenge.ForumHub.domain.respostas;

import Alura.Challenge.ForumHub.domain.topicos.Topico;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Table(name = "respostas")
@Entity(name = "Resposta")
@EqualsAndHashCode(of = "id")
public class Resposta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String mensagem;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "topico_id")
    private Topico topico;

    private LocalDateTime dataCriacao;

    private String autor;

    public Resposta() {
    }

    public Resposta(DadosResposta dados, Topico topico) {
        this.mensagem = dados.mensagem();
        this.autor = dados.autor();
        this.topico = topico;
        this.dataCriacao = LocalDateTime.now();
    }

    public Resposta(Long id, String mensagem, Topico topico, LocalDateTime dataCriacao, String autor) {
        this.mensagem = mensagem;
        this.topico = topico;
        this.dataCriacao = dataCriacao;
        this.autor = autor;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public Topico getTopico() {
        return topico;
    }

    public void setTopico(Topico topico) {
        this.topico = topico;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    @Override
    public String toString() {
        return  "-------------------------------" +
                "id Resposta: " + id +
                ", mensagem= " + mensagem +
                ", data de criação=" + dataCriacao +
                ", autor= " + autor +
                "-------------------------------";
    }
}
