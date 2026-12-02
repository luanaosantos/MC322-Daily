import java.util.ArrayList;
import java.util.List;

public class DadosDaily {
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
    public void limpar(){
        atividades.clear();
        objetivos.clear();
        planejamento.clear();
    }
    public List<Atividade> getAtividades(){
        return atividades;
    }
    public void adcionarAtividade(Atividade atividade){
        atividades.add(atividade);
    }
    public void removerAtividade(Atividade atividade){
        atividades.remove(atividade);
    }
    public List<Objetivo> getObjetivos(){
        return objetivos;
    }
    public void adcionarObjetivo(Objetivo objetivo){
        objetivos.add(objetivo);
    }
    public void removerObjetivo(Objetivo objetivo){
        objetivos.remove(objetivo);
    }
    public List<MeuDia> getPlanejamento(){
        return planejamento;
    }
    public void adcionarMeuDia(MeuDia meuDia){
        planejamento.add(meuDia);
    }
    public void removerMeuDia(MeuDia meuDia){
        planejamento.remove(meuDia);
    }
}
