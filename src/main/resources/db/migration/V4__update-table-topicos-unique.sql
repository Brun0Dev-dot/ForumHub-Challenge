ALTER TABLE topicos
ADD CONSTRAINT unique_titulo UNIQUE (titulo),
ADD CONSTRAINT unique_mensagem UNIQUE (mensagem);