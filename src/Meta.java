public class Meta extends Objetivo{
    private PeriodoMeta periodo;
    private int alvo;
    private int realizado;

    public Meta(String titulo, PeriodoMeta periodo, int alvo){
        this(titulo);
        this.periodo = periodo;
        this.alvo = alvo;
        this.realizado = 0;
    }
    private void registrarProgresso(int qtd){
        realizado = realizado + quantidade;
    }
    @Override
    public double calcularProgresso(){
        if(alvo != 0){
        return (realizado/alvo);
        }
        else{
            return 1.0;
        }
    }
}