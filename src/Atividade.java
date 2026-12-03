import java.util.UUID;
import java.util.Set;
import java.util.HashSet;

public abstract class Atividade implements Concluivel, java.io.Serializable{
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
        this.tags = tags == null ? new HashSet<>() : new HashSet<>(tags);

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
    public UUID getId() { return id; }
    void definirIdInterno(UUID id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public String getDescricao() { return descricao; }
    public CategoriaAtividade getCategoria() { return categoria; }
    public Set<String> getTags() { return new HashSet<>(tags); }
    public void alterarDados(String titulo, String descricao, CategoriaAtividade categoria, Set<String> tags) {
        if (titulo == null || titulo.isBlank()) throw new IllegalArgumentException("O título não pode ser vazio.");
        if (descricao == null || descricao.isBlank()) throw new IllegalArgumentException("A descrição não pode ser vazia.");
        this.titulo = titulo;
        this.descricao = descricao;
        this.categoria = categoria;
        this.tags = tags == null ? new HashSet<>() : new HashSet<>(tags);
    }
    public abstract int getDuracaoMinutos();
}
