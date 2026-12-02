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
        this.id = UUID.randomUUID();
    }
    public abstract double calcularProgresso();
}