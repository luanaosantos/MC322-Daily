import java.util.UUID;
import java.util.Set;

public abstract class Atividade {
    private UUID id;
    private String titulo;
    private String descricao;
    private boolean concluida;
    private String categoria;
    private Set<String> tags;

    public boolean concluida(){
        return concluida;
    }

    public UUID getId() {
        return id;
    }

    public int getDuracaoMinutos(){
        //Criar função
    }
}
