import java.util.UUID;
import java.util.Set;
import java.util.HashSet;

public abstract class Atividade implements Concluivel{
    private UUID id;
    private String titulo;
    private String descricao;
    private boolean concluida;
    private CategoriaAtividade categoria;
    private Set<String> tags;

    public Atividade(String titulo, String descricao, CategoriaAtividade categoria, Set<String> tags){
        if (titulo == null || titulo.isBlank()){
            throw new IllegalArgumentException(
                "O título não pode ser nulo"
            );
        }
        if (descricao == null || descricao.isBlank()){
            throw new IllegalArgumentException(
                "A descrição não pode ser nula"
            );
        }
        this.id = UUID.randomUUID();
        this.titulo = titulo;
        this.descricao = descricao;
        this.concluida = false;
        this.categoria = categoria;
        this.tags = new HashSet<>();

    }
    
    public void concluir(){
        concluida = true;
    }
    public void reabrir(){
        concluida = false;
    }
    public boolean concluida(){
        return concluida;
    }
    public UUID getId() {
        return id;
    }
    public abstract int getDuracaoMinutos();
}
