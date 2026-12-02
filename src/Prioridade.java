public enum Prioridade {
    BAIXA("Baixa"), MEDIA("Média"), ALTA("Alta");

     private final String descricao;

    /**
     * Guarda o texto da prioridade.
     *
     * @param descricao descricao legivel da prioridade
     */
    Prioridade(String descricao) {
        this.descricao = descricao;
    }

    /**
     * Retorna o texto da prioridade.
     *
     * @return descricao usada nos menus
     */
    public String getDescricao() {
        return descricao;
    }
}

