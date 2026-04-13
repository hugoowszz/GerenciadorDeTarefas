import br.edu.model.Prioridade;
import br.edu.model.Status;
import br.edu.model.Tarefa;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDateTime;

public class TarefaTests {
    @Test
    void DeveCriarTarefa() {
        LocalDateTime inicio = LocalDateTime.now();
        Tarefa tarefa = new Tarefa(1, "Limpar o quarto", "O quarto deve estar impecavel", Prioridade.MEDIA, Status.EM_ANDAMENTO, inicio, null);

        assertEquals(1, tarefa.id());
        assertEquals("Limpar o quarto", tarefa.titulo());
        assertEquals("O quarto deve estar impecavel", tarefa.descricao());
        assertEquals(Prioridade.MEDIA, tarefa.prioridade());
        assertEquals(Status.EM_ANDAMENTO, tarefa.status());
        assertEquals(inicio, tarefa.dataCriacao());
        assertEquals(null, tarefa.dataConclusao());
    }
}
