import java.time.*;
import java.util.Set;

public class Tarefa extends Atividade {

    private LocalDate prazo;
    private Prioridade prioridade;
    private int duracaoMin;

    public Tarefa(String titulo, LocalDate prazo, int duracaoMin, Prioridade prioridade, 
                  String descricao, CategoriaAtividade categoria, Set<String> tags){
        super(titulo, descricao, categoria, tags);
        if (prazo == null){
            throw new IllegalArgumentException(
                "O prazo não pode ser nulo"
            );
        }
        if (!(duracaoMin > 0)){
            throw new IllegalArgumentException("A duração precisa ser maior que 0");
        }
        if (prioridade == null){
            throw new IllegalArgumentException("A prioridade não pode ser nula");
        }
        this.prazo = prazo;
        this.duracaoMin = duracaoMin;
        this.prioridade = prioridade;
    }
    @Override 
    public int getDuracaoMinutos(){
        return duracaoMin;
    }
    public void alterarPrazo(LocalDate prazo){
        if (prazo == null){
            throw new IllegalArgumentException(
                "O prazo não pode ser nulo"
            );
        }
        this.prazo = prazo;
    }
    public void alterarPrioridade(Prioridade prioridade){
        if (prioridade == null){
            throw new IllegalArgumentException("A prioridade não pode ser nula");
        }
        this.prioridade = prioridade;
    }

    public Prioridade getPrioridade(){
        return prioridade;
    }

    public LocalDate getPrazo(){
        return  prazo;
    }
}
