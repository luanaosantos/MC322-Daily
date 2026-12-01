import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class OrdenacaoPorPrioridade implements EstrategiaOrdenacao {

    @Override
    public List<Tarefa> ordenar(List<Tarefa> tarefas) {
        Objects.requireNonNull(tarefas, "A lista de tarefas não pode ser nula.");

        List<Tarefa> resultado = new ArrayList<>(tarefas);
        // O enum do projeto está declarado na ordem BAIXA, MEDIA, ALTA.
        // A ordenação decrescente coloca ALTA primeiro.
        resultado.sort(Comparator.comparingInt(
                (Tarefa tarefa) -> tarefa.getPrioridade().ordinal()
        ).reversed());
        return resultado;
    }
}
