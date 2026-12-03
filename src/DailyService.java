import java.io.IOException;
import java.util.List;
import java.util.UUID;

public class DailyService {
    private final DadosDaily dados;
    private final RepositorioArquivo repositorio;
    public DailyService(DadosDaily dados, RepositorioArquivo repositorio) {
        if (dados == null || repositorio == null) throw new IllegalArgumentException("Dados e repositório são obrigatórios.");
        this.dados = dados; this.repositorio = repositorio;
    }
    public void cadastrarAtividade(Atividade atividade) {
        if (atividade == null) throw new IllegalArgumentException("Atividade inválida.");
        validarConflitoCompromisso(atividade, null);
        dados.getAtividades().add(atividade);
        salvar();
    }
    public void removerAtividade(Atividade atividade) { if (atividade == null) throw new IllegalArgumentException("Atividade inválida."); dados.getAtividades().remove(atividade); salvar(); }
    public List<Atividade> listarAtividades() { return dados.getAtividades(); }
    public void editarAtividade(UUID id, Atividade alterada) {
        if (id == null || alterada == null) throw new IllegalArgumentException("Identificador e atividade são obrigatórios.");
        List<Atividade> lista = dados.getAtividades();
        for (int i=0; i<lista.size(); i++) if (lista.get(i).getId().equals(id)) {
            validarConflitoCompromisso(alterada, id);
            Atividade antiga = lista.get(i);
            alterada.definirIdInterno(antiga.getId());
            lista.set(i, alterada);
            for (MeuDia dia : dados.getPlanejamento()) dia.substituirAtividade(id, alterada);
            salvar(); return;
        }
        throw new IllegalArgumentException("Atividade não encontrada.");
    }
    public void cadastrarObjetivo(Objetivo objetivo) { if (objetivo == null) throw new IllegalArgumentException("Objetivo inválido."); dados.getObjetivos().add(objetivo); salvar(); }
    public void removerObjetivo(Objetivo objetivo) { if (objetivo == null) throw new IllegalArgumentException("Objetivo inválido."); dados.getObjetivos().remove(objetivo); salvar(); }
    public List<Objetivo> listarObjetivos() { return dados.getObjetivos(); }
    public void editarObjetivo(UUID id, Objetivo alterado) {
        if (id == null || alterado == null) throw new IllegalArgumentException("Identificador e objetivo são obrigatórios.");
        List<Objetivo> lista = dados.getObjetivos();
        for (int i=0; i<lista.size(); i++) if (lista.get(i).getId().equals(id)) { alterado.definirIdInterno(lista.get(i).getId()); lista.set(i, alterado); salvar(); return; }
        throw new IllegalArgumentException("Objetivo não encontrado.");
    }
    private void validarConflitoCompromisso(Atividade atividade, UUID ignorarId) {
        if (!(atividade instanceof Compromisso)) return;
        Compromisso novo = (Compromisso) atividade;
        for (Atividade existente : dados.getAtividades()) {
            if (existente instanceof Compromisso && (ignorarId == null || !existente.getId().equals(ignorarId))) {
                Compromisso atual = (Compromisso) existente;
                boolean sobrepoe = novo.getInicio().isBefore(atual.getFim()) && novo.getFim().isAfter(atual.getInicio());
                if (sobrepoe) throw new IllegalArgumentException("Conflito de horário com o compromisso: " + atual.getTitulo());
            }
        }
    }
    public MeuDia obterOuCriarMeuDia(java.time.LocalDate data) {
        if (data == null) throw new IllegalArgumentException("A data não pode ser nula.");
        for (MeuDia dia : dados.getPlanejamento()) if (dia.getData().equals(data)) return dia;
        MeuDia novo = new MeuDia(data, dados.getUsuario().getPreferencias().getTempoPadraoMin());
        dados.getPlanejamento().add(novo); salvar(); return novo;
    }
    public DadosDaily getDados() { return dados; }
    public void salvar() { try { repositorio.salvar(dados); } catch (IOException e) { throw new IllegalStateException("Não foi possível salvar os dados: " + e.getMessage(), e); } }
}
