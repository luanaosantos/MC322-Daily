public enum PeriodoMeta{
    DIARIO("Diário"), MENSAL("Mensal"), ANUAL("Anual");

     private final String descricao;

    /**
     * Guarda o texto do período da meta.
     *
     * @param descricao descricao legivel do estado
     */
    PeriodoMeta(String descricao) {
        this.descricao = descricao;
    }

    /**
     * Retorna o texto do período da meta.
     *
     * @return descricao usada nos menus
     */
    public String getDescricao() {
        return descricao;
    }
}