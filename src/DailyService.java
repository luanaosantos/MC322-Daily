import java.util.List;
import java.util.UUID;

public class DailyService {
    private DadosDaily dados;
    private final RepositorioArquivo repositorio;
    
    public DailyService(DadosDaily dados, RepositorioArquivo repositorio){
        if (dados == null){
            throw new IllegalArgumentException(
                "Os dados não podem ser nulos"
            );
        }
        if (repositorio == null){
            throw new IllegalArgumentException(
                "O repositório não pode ser nulo"
            );
        }
        this.dados = dados;
        this.repositorio = repositorio;
    }
    public void cadastrarAtividade(Atividade atividade){
        if (atividade == null){
            throw new IllegalArgumentException(
                "A atividade não pode ser nula"
            );
        }
        dados.getAtividades().add(atividade);
        salvar();
    }
    public void removerAtividade(Atividade atividade){
        if (atividade == null){
            throw new IllegalArgumentException(
                "A atividade não pode ser nula"
            );
        }
        dados.getAtividades().remove(atividade);
        salvar();
    }
    public List<Atividade> listarAtividades(){
        return dados.getAtividades();
    }
    public void editarAtividade(UUID id, Atividade atividadeAlterada){
        List<Atividade> atividades = dados.getAtividades();
        Boolean idFoiEncontrado = false;
        if (id == null){
            throw new IllegalArgumentException(
                "O id não pode ser nulo"
            );
        }
        for (Atividade atividade : atividades){
            if (atividade.getId() == id){
                removerAtividade(atividade);
                cadastrarAtividade(atividadeAlterada);
                salvar();
                idFoiEncontrado = true;
                break;
            }
        }
        if (!idFoiEncontrado){
            throw new IllegalArgumentException(
                "O id informado não coresponde a nenhuma atividade"
            );
        }
    }
    public void cadastrarObjetivo(Objetivo objetivo){
        if (objetivo == null){
            throw new IllegalArgumentException(
                "O objetivo não pode ser nulo"
            );
        }
        dados.getObjetivos().add(objetivo);
        salvar();
    }
    public void removerObjetivo(Objetivo objetivo){
        if (objetivo == null){
            throw new IllegalArgumentException(
                "O objetivo não pode ser nulo"
            );
        }
        dados.getObjetivos().remove(objetivo);
        salvar();
    }
    public List<Objetivo> listarObjetivos(){
        return dados.getObjetivos();
    }
    public void editarObjetivo(UUID id, Objetivo objetivoAlterado){
        List<Objetivo> objetivos = dados.getObjetivos();
        Boolean idFoiEncontrado = false;
        if (id == null){
            throw new IllegalArgumentException(
                "O id não pode ser nulo"
            );
        }
        for (Objetivo objetivo : objetivos){
            if (objetivo.getId() == id){
                removerObjetivo(objetivo);
                cadastrarObjetivo(objetivoAlterado);
                salvar();
                idFoiEncontrado = true;
                break;
            }
        }
        if (!idFoiEncontrado){
            throw new IllegalArgumentException(
                "O id informado não coresponde a nenhum objetivo"
            );
        }
    }
    public void salvar(){
        repositorio.salvar(dados);
    }
    public void carregar(){
        this.repositorio = repositorio.carregar();
    }
}
