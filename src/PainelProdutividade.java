import java.util.List;

public class PainelProdutividade {

    public int calcularTarefasConcluidas(List<Atividade> atividades){
        int contador = 0;
        for (Atividade atividade : atividades){
            if(atividade.concluida()){
                contador = contador + 1;
            }
        }
        return contador;
    }
    public int calcularHabitosRealizados(List<Habito> habitos){
        return habitos.size();
    }
    public int calcularMetasConcluidas(List<Meta> metas){
        int contador = 0;
        for (Meta meta : metas){
            if(meta.calcularProgresso() == 1.0){
                contador = contador + 1;
            }
        }
        return contador;
    }
}
