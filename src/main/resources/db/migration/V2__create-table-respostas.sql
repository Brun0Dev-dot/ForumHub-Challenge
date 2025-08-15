CREATE TABLE respostas (
    id BIGINT NOT NULL AUTO_INCREMENT,
    mensagem VARCHAR(500) NOT NULL,
    topico_id BIGINT NOT NULL,
    data_criacao DATETIME NOT NULL,
    autor VARCHAR(100) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_resposta_topico
        FOREIGN KEY (topico_id) REFERENCES topicos(id)
);