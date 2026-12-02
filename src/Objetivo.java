import java.util.UUID;

public abstract class Objetivo{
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

    public UUID getId(){
        return id;
    }
    public String getNome(){
        return nome;
    }
    public void alterarNome(String nome){
        this.nome = nome;
    }
}