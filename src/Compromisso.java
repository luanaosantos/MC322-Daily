import java.time.LocalDateTime;
import java.util.Set;

public class Compromisso extends Atividade{
    private LocalDateTime inicio;
    private LOcalDateTime fim;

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
    
}
