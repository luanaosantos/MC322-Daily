import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class OrdenacaoPorPrazo implements EstrategiaOrdenacao {

    @Override
    public List<Tarefa> ordenar(List<Tarefa> tarefas) {
        Objects.requireNonNull(tarefas, "A lista de tarefas não pode ser nula.");

        List<Tarefa> resultado = new ArrayList<>(tarefas);
        // Primeiro aparecem as tarefas com prazo mais próximo.
        resultado.sort(Comparator.comparing(Tarefa::getPrazo,
                Comparator.nullsLast(Comparator.naturalOrder())));
        return resultado;
    }
}
