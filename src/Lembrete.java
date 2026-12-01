import java.time.LocalDateTime;

public class Lembrete {
    private LocalDateTime horario;
    private boolean ativo;

    public Lembrete(LocalDateTime horario){
        this.horario = horario;
        ativo = true;
    }
    public void ativar(){
        ativo = true;
    }
    public void desativar(){
        ativo = false;
    }
}
