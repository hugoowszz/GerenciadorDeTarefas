package br.edu;

import br.edu.model.Prioridade;
import br.edu.model.Status;
import br.edu.model.Tarefa;

import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        Tarefa tarefa = new Tarefa(1, "Limpar o quarto", "O quarto deve estar impecavel", Prioridade.MEDIA, Status.EM_ANDAMENTO, LocalDateTime.now(), null);
        System.out.println(tarefa);
        }
    }
