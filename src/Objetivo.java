import java.util.UUID;

public abstract class Objetivo implements java.io.Serializable{
    private UUID id;
    private String nome;

    public Objetivo(String titulo){
        if (titulo == null || titulo.isBlank()){
            throw new IllegalArgumentException(
                "O título não pode ser vazio"
            );
        }
        nome = titulo;
        id = UUID.randomUUID();
    }
    public abstract double calcularProgresso();

    public UUID getId(){ return id; }
    void definirIdInterno(UUID id) { this.id = id; }
    public String getNome(){
        return nome;
    }
    public void alterarNome(String nome){
        if (nome == null || nome.isBlank()) throw new IllegalArgumentException("O título não pode ser vazio.");
        this.nome = nome;
    }
}