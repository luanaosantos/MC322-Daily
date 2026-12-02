import java.util.ArrayList;
import java.util.List;

public class OrdenacaoPorPrazo implements EstrategiaOrdenacao {

    @Override
    public List<Tarefa> ordenar(List<Tarefa> tarefas) {
        List<Tarefa> resultado = new ArrayList<>(tarefas);
        for (int i = 0; i < resultado.size(); i++) {
            for (int j = i + 1; j < resultado.size(); j++) {
                if (resultado.get(i).getPrazo().isAfter(resultado.get(j).getPrazo())) {
                    Tarefa temp = resultado.get(i);
                    resultado.set(i, resultado.get(j));
                    resultado.set(j, temp);
                }
            }
        }
        return resultado;
    }
}
