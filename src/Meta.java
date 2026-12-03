public class Meta extends Objetivo {
    private PeriodoMeta periodo;
    private int alvo;
    private int realizado;

    public Meta(String titulo, PeriodoMeta periodo, int alvo) {
        super(titulo);
        if (periodo == null) throw new IllegalArgumentException("O período não pode ser nulo.");
        if (alvo <= 0) throw new IllegalArgumentException("O alvo deve ser positivo.");
        this.periodo = periodo;
        this.alvo = alvo;
        this.realizado = 0;
    }
    public void registrarProgresso(int qtd) {
        if (qtd <= 0) throw new IllegalArgumentException("O avanço deve ser positivo.");
        realizado += qtd;
    }
    @Override public double calcularProgresso() { return Math.min(1.0, (double) realizado / alvo); }
    public PeriodoMeta getPeriodo() { return periodo; }
    public int getAlvo() { return alvo; }
    public int getRealizado() { return realizado; }
}
