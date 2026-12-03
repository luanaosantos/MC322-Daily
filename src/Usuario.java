import java.util.UUID;

public class Usuario implements java.io.Serializable {
    private UUID id;
    private String nome;
    private Preferencias preferencias;

    public Usuario(String nome){
        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException(
                "O nome não pode ser vazio"
            );
        }
        this.nome = nome;
        id = UUID.randomUUID();
        this.preferencias = new Preferencias();
    }
    public UUID getId(){
        return id;
    }
    public String getNome(){
        return nome;
    }
    public void alterarNome(String nome){
        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException(
                "O nome não pode ser vazio"
            );
        }
        this.nome = nome;
    }
    public Preferencias getPreferencias(){
        return preferencias;
    }

}
