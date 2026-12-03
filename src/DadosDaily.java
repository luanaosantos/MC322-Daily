import java.util.ArrayList;
import java.util.List;

public class DadosDaily implements java.io.Serializable {
    private Usuario usuario;
    private List<Atividade> atividades;
    private List<Objetivo> objetivos;
    private List<MeuDia> planejamento;


    public DadosDaily(Usuario usuario){
        if(usuario == null){
            throw new IllegalArgumentException(
                "O usuário não pode ser nulo"
            );
        }
        this.usuario = usuario;
        this.atividades = new ArrayList<>();
        this.objetivos = new ArrayList<>();
        this.planejamento = new ArrayList<>();
    }
    public Usuario getUsuario(){ return usuario; }
    public void limpar(){
        atividades.clear();
        objetivos.clear();
        planejamento.clear();
    }
    public List<Atividade> getAtividades(){
        return atividades;
    }
    public List<Objetivo> getObjetivos(){
        return objetivos;
    }
    public List<MeuDia> getPlanejamento(){
        return planejamento;
    }
}
