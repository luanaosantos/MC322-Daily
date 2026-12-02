import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Set;

public class Compromisso extends Atividade implements Agendavel{
    private LocalDateTime inicio;
    private LocalDateTime fim;

    public Compromisso(String titulo, String descricao, CategoriaAtividade categoria, Set<String> tags, 
                       LocalDateTime inicio, LocalDateTime fim)
        {
        super(titulo, descricao, categoria, tags);
        if (inicio == null){
            throw new IllegalArgumentException(
                "O horário de início não pode ser nulo"
            );
        }
        if (fim == null){
            throw new IllegalArgumentException(
                "O horário final não pode ser nulo"
            );
        }
        this.inicio = inicio;
        this.fim = fim;
    }
    @Override 
    public LocalDateTime getInicio(){
        return inicio;
    }
    @Override 
    public LocalDateTime getFim(){
        return fim;
    }
    @Override 
    public int getDuracaoMinutos(){
        return (int) Duration.between(inicio, fim).toMinutes();
    }
    public void alterarHorario(LocalDateTime inicio, LocalDateTime fim){
        if (inicio == null){
            throw new IllegalArgumentException(
                "O horário de início não pode ser nulo"
            );
        }
        if (fim == null){
            throw new IllegalArgumentException(
                "O horário final não pode ser nulo"
            );
        }
        this.inicio = inicio;
        this.fim = fim;
    }
}
