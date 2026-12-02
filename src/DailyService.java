import java.util.List;

public class DailyService {
    private DadosDaily dados;

    public void cadastrarAtividade(Atividade atividade){
        if (atividade == null){
            throw new IllegalArgumentException(
                "A atividade não pode ser nula"
            );
        }
        dados.getAtividades().add(atividade);
    }
    public void removerAtividade(Atividade atividade){
        if (atividade == null){
            throw new IllegalArgumentException(
                "A atividade não pode ser nula"
            );
        }
        dados.getAtividades().remove(atividade);
    }
    public List<Atividade> listarAtividades(){
        return dados.getAtividades();
    }
}
