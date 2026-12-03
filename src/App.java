import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.nio.file.Path;
import java.time.*;
import java.util.*;

public class App extends Application {
    private DailyService service;
    private DadosDaily dados;
    private RepositorioArquivo repositorio;
    private final ObservableList<Atividade> atividadesVisiveis = FXCollections.observableArrayList();
    private TableView<Atividade> tabelaAtividades;
    private DatePicker dataMeuDia;
    private ListView<String> listaMeuDia;
    private Label resumoMeuDia;
    private String ordenacaoAtual = "Cadastro";

    @Override public void start(Stage stage) {
        repositorio = new RepositorioArquivo(Path.of(System.getProperty("user.home"), ".daily", "dados.ser"));
        try {
            dados = repositorio.carregar();
            if (dados == null) dados = new DadosDaily(new Usuario("Usuário"));
        } catch (Exception e) {
            dados = new DadosDaily(new Usuario("Usuário"));
            mostrarErro("Não foi possível carregar os dados. Um perfil novo foi iniciado.", e);
        }
        service = new DailyService(dados, repositorio);
        atualizarAtividades();

        BorderPane raiz = new BorderPane();
        raiz.setPadding(new Insets(18));
        Label titulo = new Label("DAILY"); titulo.setStyle("-fx-font-size: 28px; -fx-font-weight: bold;");
        Label subtitulo = new Label("Seu dia no seu tempo"); subtitulo.setStyle("-fx-text-fill: #64748b;");
        VBox cabecalho = new VBox(2, titulo, subtitulo); cabecalho.setPadding(new Insets(0,0,16,0));
        raiz.setTop(cabecalho);

        TabPane abas = new TabPane();
        abas.getTabs().add(criarAbaAtividades());
        abas.getTabs().add(criarAbaMeuDia());
        abas.getTabs().add(criarAbaObjetivos());
        abas.getTabs().add(criarAbaPreferencias());
        abas.getTabs().add(criarAbaProdutividade());
        raiz.setCenter(abas);
        Scene cena = new Scene(raiz, 1100, 720);
        aplicarTema(cena);
        stage.setTitle("DAILY — Seu dia no seu tempo"); stage.setMinWidth(900); stage.setMinHeight(620); stage.setScene(cena); stage.show();
    }

    private Tab criarAbaAtividades() {
        tabelaAtividades = new TableView<>(); tabelaAtividades.setItems(atividadesVisiveis);
        TableColumn<Atividade,String> titulo = new TableColumn<>("Atividade"); titulo.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getTitulo())); titulo.setPrefWidth(230);
        TableColumn<Atividade,String> tipo = new TableColumn<>("Tipo"); tipo.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue() instanceof Tarefa ? "Tarefa" : "Compromisso"));
        TableColumn<Atividade,String> prazo = new TableColumn<>("Prazo / Horário"); prazo.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(descreverData(c.getValue()))); prazo.setPrefWidth(190);
        TableColumn<Atividade,String> prioridade = new TableColumn<>("Prioridade"); prioridade.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue() instanceof Tarefa ? ((Tarefa)c.getValue()).getPrioridade().getDescricao() : "—"));
        TableColumn<Atividade,String> categoria = new TableColumn<>("Categoria"); categoria.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getCategoria() == null ? "—" : c.getValue().getCategoria().getDescricao()));
        TableColumn<Atividade,String> tags = new TableColumn<>("Tags"); tags.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(String.join(", ", c.getValue().getTags())));
        TableColumn<Atividade,String> estado = new TableColumn<>("Estado"); estado.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().concluida() ? "Concluída" : "Pendente"));
        tabelaAtividades.getColumns().addAll(titulo,tipo,prazo,prioridade,categoria,tags,estado); tabelaAtividades.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        Button novaTarefa = new Button("+ Nova tarefa"); novaTarefa.setOnAction(e -> dialogoTarefa(null));
        Button novoCompromisso = new Button("+ Compromisso"); novoCompromisso.setOnAction(e -> dialogoCompromisso(null));
        Button editar = new Button("Editar"); editar.setOnAction(e -> editarSelecionada());
        Button concluir = new Button("Concluir / reabrir"); concluir.setOnAction(e -> alternarConclusao());
        Button excluir = new Button("Excluir"); excluir.setOnAction(e -> excluirSelecionada());
        TextField busca = new TextField(); busca.setPromptText("Pesquisar atividade, categoria ou tag..."); busca.textProperty().addListener((o,a,b)->filtrar(b));
        ComboBox<String> ordenar = new ComboBox<>(FXCollections.observableArrayList("Cadastro", "Prazo", "Prioridade")); ordenar.setValue("Cadastro"); ordenar.setOnAction(e -> { ordenacaoAtual = ordenar.getValue(); filtrar(busca.getText()); });
        HBox acoes = new HBox(8,novaTarefa,novoCompromisso,editar,concluir,excluir,new Label("Ordenar:"),ordenar); acoes.setPadding(new Insets(0,0,10,0));
        VBox conteudo = new VBox(10,busca,acoes,tabelaAtividades); VBox.setVgrow(tabelaAtividades,Priority.ALWAYS); conteudo.setPadding(new Insets(12));
        return new Tab("Atividades",conteudo);
    }

    private Tab criarAbaMeuDia() {
        dataMeuDia = new DatePicker(LocalDate.now()); Button carregar = new Button("Abrir planejamento"); carregar.setOnAction(e -> atualizarMeuDia());
        HBox topo = new HBox(10,new Label("Data:"),dataMeuDia,carregar); listaMeuDia = new ListView<>(); resumoMeuDia = new Label();
        Button adicionar = new Button("Adicionar atividade selecionada"); adicionar.setOnAction(e -> adicionarAoMeuDia());
        Button remover = new Button("Remover do planejamento"); remover.setOnAction(e -> removerDoMeuDia());
        VBox box = new VBox(12,topo,new Label("Atividades planejadas"),listaMeuDia,resumoMeuDia,new HBox(8,adicionar,remover)); box.setPadding(new Insets(12)); VBox.setVgrow(listaMeuDia,Priority.ALWAYS);
        atualizarMeuDia(); return new Tab("Meu Dia",box);
    }

    private Tab criarAbaObjetivos() {
        ListView<String> lista = new ListView<>(); atualizarListaObjetivos(lista);
        TextField nomeMeta = new TextField(); nomeMeta.setPromptText("Nome da meta");
        Spinner<Integer> alvo = new Spinner<>(1,100000,10);
        ComboBox<PeriodoMeta> periodo = new ComboBox<>(FXCollections.observableArrayList(PeriodoMeta.values())); periodo.getSelectionModel().select(0);
        Button cadastrarMeta = new Button("Cadastrar meta"); cadastrarMeta.setOnAction(e -> { try { service.cadastrarObjetivo(new Meta(nomeMeta.getText(),periodo.getValue(),alvo.getValue())); nomeMeta.clear(); atualizarListaObjetivos(lista); } catch(Exception ex){ alerta(ex.getMessage()); } });
        HBox formMeta = new HBox(8,nomeMeta,new Label("Alvo:"),alvo,periodo,cadastrarMeta);

        TextField nomeHabito = new TextField(); nomeHabito.setPromptText("Nome do hábito");
        CheckBox seg=new CheckBox("Seg"),ter=new CheckBox("Ter"),qua=new CheckBox("Qua"),qui=new CheckBox("Qui"),sex=new CheckBox("Sex"),sab=new CheckBox("Sáb"),dom=new CheckBox("Dom");
        Button cadastrarHabito = new Button("Cadastrar hábito");
        cadastrarHabito.setOnAction(e -> { try { Set<DayOfWeek> dias=EnumSet.noneOf(DayOfWeek.class); if(seg.isSelected())dias.add(DayOfWeek.MONDAY); if(ter.isSelected())dias.add(DayOfWeek.TUESDAY); if(qua.isSelected())dias.add(DayOfWeek.WEDNESDAY); if(qui.isSelected())dias.add(DayOfWeek.THURSDAY); if(sex.isSelected())dias.add(DayOfWeek.FRIDAY); if(sab.isSelected())dias.add(DayOfWeek.SATURDAY); if(dom.isSelected())dias.add(DayOfWeek.SUNDAY); service.cadastrarObjetivo(new Habito(nomeHabito.getText(),dias)); nomeHabito.clear(); for(CheckBox c:List.of(seg,ter,qua,qui,sex,sab,dom))c.setSelected(false); atualizarListaObjetivos(lista); } catch(Exception ex){ alerta(ex.getMessage()); } });
        HBox formHabito = new HBox(8,nomeHabito,seg,ter,qua,qui,sex,sab,dom,cadastrarHabito);

        Spinner<Integer> avancar=new Spinner<>(1,100000,1); Button registrar=new Button("Registrar avanço / realização hoje");
        registrar.setOnAction(e->{ int idx=lista.getSelectionModel().getSelectedIndex(); if(idx<0||idx>=dados.getObjetivos().size()){alerta("Selecione uma meta ou hábito.");return;} try { Objetivo o=dados.getObjetivos().get(idx); if(o instanceof Meta)((Meta)o).registrarProgresso(avancar.getValue()); else if(o instanceof Habito)((Habito)o).registrarRealizacao(LocalDate.now()); service.salvar(); atualizarListaObjetivos(lista); } catch(Exception ex){alerta(ex.getMessage());} });
        Button excluir=new Button("Excluir objetivo selecionado"); excluir.setOnAction(e->{int idx=lista.getSelectionModel().getSelectedIndex(); if(idx>=0&&idx<dados.getObjetivos().size()){service.removerObjetivo(dados.getObjetivos().get(idx)); atualizarListaObjetivos(lista);}});
        VBox box = new VBox(12,new Label("Metas"),formMeta,new Label("Hábitos recorrentes"),formHabito,new Label("Seus objetivos"),lista,new HBox(8,new Label("Avanço da meta:"),avancar,registrar,excluir)); box.setPadding(new Insets(12)); VBox.setVgrow(lista,Priority.ALWAYS);
        return new Tab("Metas e hábitos",box);
    }

    private Tab criarAbaPreferencias() {
        CheckBox escuro = new CheckBox("Usar tema escuro"); escuro.setSelected(dados.getUsuario().getPreferencias().isTemaEscuro());
        Spinner<Integer> horas = new Spinner<>(1,24,Math.max(1,dados.getUsuario().getPreferencias().getTempoPadraoMin()/60));
        Button salvar = new Button("Salvar preferências"); salvar.setOnAction(e -> { try { dados.getUsuario().getPreferencias().definirTema(escuro.isSelected()); dados.getUsuario().getPreferencias().definirTempoPadrao(horas.getValue()*60); service.salvar(); alerta("Preferências salvas."); } catch(Exception ex){ alerta(ex.getMessage()); } });
        VBox box = new VBox(14,new Label("Personalize seu DAILY"),escuro,new HBox(8,new Label("Tempo diário padrão (horas):"),horas),salvar); box.setPadding(new Insets(18));
        return new Tab("Preferências",box);
    }

    private Tab criarAbaProdutividade() {
        VBox box = new VBox(12); box.setPadding(new Insets(18));
        Button atualizar = new Button("Atualizar indicadores"); Label concluidas = new Label(); Label habitos = new Label(); Label metas = new Label();
        Runnable refresh = () -> { int c=0,h=0,m=0; for(Atividade a:dados.getAtividades()) if(a.concluida()) c++; for(Objetivo o:dados.getObjetivos()){ if(o instanceof Habito && o.calcularProgresso()>=1.0)h++; if(o instanceof Meta && o.calcularProgresso()>=1.0)m++; } concluidas.setText("Atividades concluídas: "+c); habitos.setText("Hábitos com a semana completa: "+h); metas.setText("Metas atingidas: "+m); };
        atualizar.setOnAction(e->refresh.run()); refresh.run(); box.getChildren().addAll(new Label("Resumo de produtividade"),concluidas,habitos,metas,atualizar);
        return new Tab("Produtividade",box);
    }

    private void dialogoTarefa(Atividade existente) {
        TextField titulo=new TextField(); titulo.setPromptText("Título"); TextArea descricao=new TextArea(); descricao.setPromptText("Descrição"); descricao.setPrefRowCount(3); TextField tags=new TextField(); tags.setPromptText("Tags separadas por vírgula");
        DatePicker prazo=new DatePicker(LocalDate.now()); Spinner<Integer> duracao=new Spinner<>(1,1440,30); ComboBox<Prioridade> prioridade=new ComboBox<>(FXCollections.observableArrayList(Prioridade.values())); prioridade.setValue(Prioridade.MEDIA); ComboBox<CategoriaAtividade> categoria=new ComboBox<>(FXCollections.observableArrayList(CategoriaAtividade.values())); categoria.setValue(CategoriaAtividade.OUTROS);
        if(existente instanceof Tarefa){ Tarefa t=(Tarefa)existente; titulo.setText(t.getTitulo()); descricao.setText(t.getDescricao()); prazo.setValue(t.getPrazo()); duracao.getValueFactory().setValue(t.getDuracaoMinutos()); prioridade.setValue(t.getPrioridade()); categoria.setValue(t.getCategoria()); tags.setText(String.join(", ",t.getTags())); }
        Dialog<ButtonType> d=new Dialog<>(); d.setTitle(existente==null?"Nova tarefa":"Editar tarefa"); d.getDialogPane().getButtonTypes().addAll(ButtonType.OK,ButtonType.CANCEL);
        GridPane g=new GridPane(); g.setHgap(10); g.setVgap(8); g.addRow(0,new Label("Título"),titulo); g.addRow(1,new Label("Descrição"),descricao); g.addRow(2,new Label("Prazo"),prazo); g.addRow(3,new Label("Duração (min)"),duracao); g.addRow(4,new Label("Prioridade"),prioridade); g.addRow(5,new Label("Categoria"),categoria); g.addRow(6,new Label("Tags"),tags); d.getDialogPane().setContent(g);
        d.showAndWait().ifPresent(bt->{ if(bt==ButtonType.OK) try { Tarefa nova=new Tarefa(titulo.getText(),prazo.getValue(),duracao.getValue(),prioridade.getValue(),descricao.getText(),categoria.getValue(),parseTags(tags.getText())); if(existente==null) service.cadastrarAtividade(nova); else service.editarAtividade(existente.getId(),nova); atualizarAtividades(); atualizarMeuDia(); } catch(Exception ex){ alerta(ex.getMessage()); } });
    }

    private void dialogoCompromisso(Atividade existente) {
        TextField titulo=new TextField(); titulo.setPromptText("Título"); TextArea descricao=new TextArea(); descricao.setPromptText("Descrição"); descricao.setPrefRowCount(2); TextField tags=new TextField(); tags.setPromptText("Tags separadas por vírgula"); DatePicker data=new DatePicker(LocalDate.now()); Spinner<Integer> inicioH=new Spinner<>(0,23,9); Spinner<Integer> inicioM=new Spinner<>(0,59,0); Spinner<Integer> fimH=new Spinner<>(0,23,10); Spinner<Integer> fimM=new Spinner<>(0,59,0); ComboBox<CategoriaAtividade> categoria=new ComboBox<>(FXCollections.observableArrayList(CategoriaAtividade.values())); categoria.setValue(CategoriaAtividade.OUTROS);
        if(existente instanceof Compromisso){ Compromisso c=(Compromisso)existente; titulo.setText(c.getTitulo()); descricao.setText(c.getDescricao()); data.setValue(c.getInicio().toLocalDate()); inicioH.getValueFactory().setValue(c.getInicio().getHour()); inicioM.getValueFactory().setValue(c.getInicio().getMinute()); fimH.getValueFactory().setValue(c.getFim().getHour()); fimM.getValueFactory().setValue(c.getFim().getMinute()); categoria.setValue(c.getCategoria()); tags.setText(String.join(", ",c.getTags())); }
        Dialog<ButtonType> d=new Dialog<>(); d.setTitle(existente==null?"Novo compromisso":"Editar compromisso"); d.getDialogPane().getButtonTypes().addAll(ButtonType.OK,ButtonType.CANCEL); GridPane g=new GridPane(); g.setHgap(8); g.setVgap(8);
        g.addRow(0,new Label("Título"),titulo); g.addRow(1,new Label("Descrição"),descricao); g.addRow(2,new Label("Data"),data); g.addRow(3,new Label("Início"),inicioH,inicioM); g.addRow(4,new Label("Fim"),fimH,fimM); g.addRow(5,new Label("Categoria"),categoria); g.addRow(6,new Label("Tags"),tags); d.getDialogPane().setContent(g);
        d.showAndWait().ifPresent(bt->{if(bt==ButtonType.OK) try { LocalDateTime ini=LocalDateTime.of(data.getValue(),LocalTime.of(inicioH.getValue(),inicioM.getValue())); LocalDateTime fim=LocalDateTime.of(data.getValue(),LocalTime.of(fimH.getValue(),fimM.getValue())); validarConflito(ini,fim,existente); Compromisso novo=new Compromisso(titulo.getText(),descricao.getText(),categoria.getValue(),parseTags(tags.getText()),ini,fim); if(existente==null) service.cadastrarAtividade(novo); else service.editarAtividade(existente.getId(),novo); atualizarAtividades(); atualizarMeuDia(); } catch(Exception ex){ alerta(ex.getMessage()); }});
    }

    private void validarConflito(LocalDateTime ini,LocalDateTime fim,Atividade ignorar){ if(!ini.isBefore(fim)) throw new IllegalArgumentException("O início deve ser anterior ao fim."); for(Atividade a:dados.getAtividades()) if(a instanceof Compromisso && (ignorar==null || !a.getId().equals(ignorar.getId()))){ Compromisso c=(Compromisso)a; if(ini.isBefore(c.getFim()) && fim.isAfter(c.getInicio())) throw new IllegalArgumentException("Esse horário conflita com o compromisso: "+c.getTitulo()); } }
    private void editarSelecionada(){ Atividade a=tabelaAtividades.getSelectionModel().getSelectedItem(); if(a instanceof Tarefa) dialogoTarefa(a); else if(a instanceof Compromisso) dialogoCompromisso(a); else alerta("Selecione uma atividade."); }
    private void alternarConclusao(){ Atividade a=tabelaAtividades.getSelectionModel().getSelectedItem(); if(a==null){alerta("Selecione uma atividade.");return;} if(a.concluida())a.reabrir();else a.concluir(); service.salvar(); atualizarAtividades(); }
    private void excluirSelecionada(){ Atividade a=tabelaAtividades.getSelectionModel().getSelectedItem(); if(a==null){alerta("Selecione uma atividade.");return;} service.removerAtividade(a); atualizarAtividades(); atualizarMeuDia(); }
    private void adicionarAoMeuDia(){ Atividade a=tabelaAtividades.getSelectionModel().getSelectedItem(); if(a==null){alerta("Selecione uma atividade na aba Atividades.");return;} MeuDia m=obterMeuDia(dataMeuDia.getValue()); m.adicionarAtividade(a); service.salvar(); atualizarMeuDia(); }
    private void removerDoMeuDia(){ int idx=listaMeuDia.getSelectionModel().getSelectedIndex(); if(idx<0)return; MeuDia m=obterMeuDia(dataMeuDia.getValue()); List<Atividade> as=m.getAtividades(); if(idx<as.size())m.removerAtividade(as.get(idx).getId()); service.salvar(); atualizarMeuDia(); }
    private MeuDia obterMeuDia(LocalDate data){ return service.obterOuCriarMeuDia(data); }
    private void atualizarMeuDia(){ if(listaMeuDia==null)return; LocalDate data=dataMeuDia.getValue()==null?LocalDate.now():dataMeuDia.getValue(); MeuDia m=obterMeuDia(data); listaMeuDia.getItems().clear(); for(Atividade a:m.getAtividades()) listaMeuDia.getItems().add(a.getTitulo()+" — "+a.getDuracaoMinutos()+" min"); resumoMeuDia.setText("Total: "+m.calcularDuracaoTotal()+" / "+m.getTempoDisponivelMin()+" min"+(m.estaSobrecarregado()?" • Sobrecarga":"")); }
    private void atualizarAtividades(){ if(tabelaAtividades!=null){ atividadesVisiveis.setAll(dados.getAtividades()); } }
    private void filtrar(String termo){
        if(tabelaAtividades==null)return;
        String t=termo==null?"":termo.toLowerCase();
        List<Atividade> filtradas=new ArrayList<>();
        for(Atividade a:dados.getAtividades()) {
            String texto=(a.getTitulo()+" "+a.getDescricao()+" "+a.getTags()+" "+(a.getCategoria()==null?"":a.getCategoria().getDescricao())).toLowerCase();
            if(texto.contains(t)) filtradas.add(a);
        }
        if(ordenacaoAtual.equals("Prazo")) {
            List<Tarefa> tarefas=new ArrayList<>(); for(Atividade a:filtradas) if(a instanceof Tarefa) tarefas.add((Tarefa)a);
            tarefas=new OrdenacaoPorPrazo().ordenar(tarefas);
            List<Atividade> ordenadas=new ArrayList<>(tarefas);
            filtradas.stream().filter(a->a instanceof Compromisso).sorted((a,b)->((Compromisso)a).getInicio().compareTo(((Compromisso)b).getInicio())).forEach(ordenadas::add);
            filtradas.stream().filter(a->!(a instanceof Tarefa)&&!(a instanceof Compromisso)).forEach(ordenadas::add); filtradas=ordenadas;
        } else if(ordenacaoAtual.equals("Prioridade")) {
            List<Tarefa> tarefas=new ArrayList<>(); for(Atividade a:filtradas) if(a instanceof Tarefa) tarefas.add((Tarefa)a);
            tarefas=new OrdenacaoPorPrioridade().ordenar(tarefas);
            List<Atividade> ordenadas=new ArrayList<>(tarefas);
            filtradas.stream().filter(a->a instanceof Compromisso).sorted((a,b)->((Compromisso)a).getInicio().compareTo(((Compromisso)b).getInicio())).forEach(ordenadas::add);
            filtradas.stream().filter(a->!(a instanceof Tarefa)&&!(a instanceof Compromisso)).forEach(ordenadas::add); filtradas=ordenadas;
        }
        atividadesVisiveis.setAll(filtradas);
    }
    private Set<String> parseTags(String texto){ Set<String> resultado=new HashSet<>(); if(texto!=null) for(String tag:texto.split(",")) if(!tag.isBlank()) resultado.add(tag.trim()); return resultado; }
    private String descreverData(Atividade a){ if(a instanceof Tarefa)return ((Tarefa)a).getPrazo().toString(); if(a instanceof Compromisso){Compromisso c=(Compromisso)a;return c.getInicio().toLocalDate()+" "+c.getInicio().toLocalTime()+"–"+c.getFim().toLocalTime();}return "—"; }
    private void atualizarListaObjetivos(ListView<String> lista){ lista.getItems().clear(); for(Objetivo o:dados.getObjetivos()) lista.getItems().add(o.getNome()+" — "+Math.round(o.calcularProgresso()*100)+"%"); }
    private void aplicarTema(Scene cena){ if(dados.getUsuario().getPreferencias().isTemaEscuro()) cena.getRoot().setStyle("-fx-base: #263238; -fx-background: #182026; -fx-control-inner-background: #263238; -fx-text-fill: #f1f5f9;"); else cena.getRoot().setStyle("-fx-font-family: 'Arial'; -fx-base: #f4f6f8;"); }
    private void alerta(String mensagem){ new Alert(Alert.AlertType.INFORMATION,mensagem,ButtonType.OK).showAndWait(); }
    private void mostrarErro(String mensagem,Exception e){ new Alert(Alert.AlertType.ERROR,mensagem+"\n"+e.getMessage(),ButtonType.OK).showAndWait(); }
    public static void main(String[] args){ launch(args); }
}
