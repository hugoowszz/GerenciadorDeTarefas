package br.edu.model;

import java.time.LocalDateTime;

public record Tarefa(
        int id,
        String titulo,
        String descricao,
        Prioridade prioridade,
        Status status,
        LocalDateTime dataCriacao,
        LocalDateTime dataConclusao
) {}
