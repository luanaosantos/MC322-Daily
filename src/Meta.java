public class Meta extends Objetivo{
    private PeriodoMeta periodo;
    private int alvo;
    private int realizado;

    public Meta(String titulo, PeriodoMeta periodo, int alvo){
        this.realizado = 0;
        super(titulo);
        if (periodo == null){
            throw new IllegalArgumentException(
                "O período não pode ser nulo"
            );
        }
        this.periodo = periodo;
        if(alvo == 0){
            throw new IllegalArgumentException("O alvo da meta não pode ser igual a 0");
        }
        this.alvo = alvo;
    }
    private void registrarProgresso(int qtd){
        realizado = realizado + qtd;
    }
    @Override
    public double calcularProgresso(){
        return realizado/alvo;
    }
}