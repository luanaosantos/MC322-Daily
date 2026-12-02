import java.util.ArrayList;
import java.util.List;

public class OrdenacaoPorPrioridade implements EstrategiaOrdenacao {

    @Override
    public List<Tarefa> ordenar(List<Tarefa> tarefas) {

        if (tarefas == null) {
            throw new IllegalArgumentException("A lista não pode ser nula.");
        }

        List<Tarefa> resultado = new ArrayList<>(tarefas);

        for (int i = 0; i < resultado.size(); i++) {
            for (int j = i + 1; j < resultado.size(); j++) {

                if (resultado.get(i).getPrioridade().ordinal()
                        < resultado.get(j).getPrioridade().ordinal()) {

                    Tarefa temp = resultado.get(i);
                    resultado.set(i, resultado.get(j));
                    resultado.set(j, temp);

                } else if (
                    resultado.get(i).getPrioridade()
                    == resultado.get(j).getPrioridade()
                    && resultado.get(i).getPrazo()
                    .isAfter(resultado.get(j).getPrazo())
                ) {

                    Tarefa temp = resultado.get(i);
                    resultado.set(i, resultado.get(j));
                    resultado.set(j, temp);
                }
            }
        }

        return resultado;
    }
}