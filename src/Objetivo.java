import java.util.UUID;

public abstract class Objetivo{
    private UUID id;
    private String nome;

    public Objetivo(String titulo){
        nome = titulo;
        this.id = UUID.randomUUID();
    }
    public abstract double calcularProgresso();
}