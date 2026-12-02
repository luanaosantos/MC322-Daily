public enum CategoriaAtividade {
    ESTUDOS("Estudos"), LAZER("Lazer"), TRABALHO("Trabalho"), 
            AUTOCUIDADO("Autocuidado"), OUTROS("Outros");

     private final String descricao;

    /**
     * Guarda o texto da categoria.
     *
     * @param descricao descricao legivel da categoria
     */

    CategoriaAtividade(String descricao) {
        this.descricao = descricao;
    }

    /**
     * Retorna o texto da categoria.
     *
     * @return descricao usada nos menus
     */

    public String getDescricao() {
        return descricao;
    }
}

