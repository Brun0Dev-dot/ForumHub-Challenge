ALTER TABLE respostas
    DROP FOREIGN KEY fk_resposta_topico;

ALTER TABLE respostas
    ADD CONSTRAINT fk_resposta_topico
        FOREIGN KEY (topico_id) REFERENCES topicos(id)
        ON DELETE CASCADE
        ON UPDATE CASCADE;