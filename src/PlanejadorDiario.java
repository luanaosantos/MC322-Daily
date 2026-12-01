import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class PlanejadorDiario {
    private EstrategiaOrdenacao estrategia;

    public void definirEstrategia(EstrategiaOrdenacao estrategia) {
        this.estrategia = Objects.requireNonNull(
                estrategia, "A estratégia de ordenação não pode ser nula.");
    }

    public List<Tarefa> ordenarTarefas(List<Tarefa> tarefas) {
        if (estrategia == null) {
            throw new IllegalStateException(
                    "Defina uma estratégia antes de ordenar as tarefas.");
        }
        return estrategia.ordenar(tarefas);
    }

    public List<Atividade> sugerirPlanejamento(MeuDia meuDia) {
        Objects.requireNonNull(meuDia, "O planejamento do dia não pode ser nulo.");

        List<Tarefa> tarefas = new ArrayList<>();
        List<Atividade> compromissos = new ArrayList<>();
        List<Atividade> outrasAtividades = new ArrayList<>();

        for (Atividade atividade : meuDia.getAtividades()) {
            if (atividade instanceof Tarefa) {
                tarefas.add((Tarefa) atividade);
            } else if (atividade instanceof Agendavel) {
                compromissos.add(atividade);
            } else {
                outrasAtividades.add(atividade);
            }
        }

        List<Atividade> resultado = new ArrayList<>();
        resultado.addAll(ordenarTarefas(tarefas));

        // F05: compromissos são apresentados em ordem de horário de início.
        compromissos.sort(Comparator.comparing(
                atividade -> ((Agendavel) atividade).getInicio()));
        resultado.addAll(compromissos);
        resultado.addAll(outrasAtividades);

        return resultado;
    }
}
