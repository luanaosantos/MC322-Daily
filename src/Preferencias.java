public class Preferencias implements java.io.Serializable {
    private boolean temaEscuro;
    private int tempoPadraoMin;

    public Preferencias() {
        this.temaEscuro = false;
        this.tempoPadraoMin = 360;
    }

    public void definirTema(boolean escuro) {
        this.temaEscuro = escuro;
    }

    public void definirTempoPadrao(int minutos) {
        if (minutos <= 0) {
            throw new IllegalArgumentException(
                    "O tempo diário padrão deve ser positivo.");
        }
        this.tempoPadraoMin = minutos;
    }

    public boolean isTemaEscuro() {
        return temaEscuro;
    }

    public int getTempoPadraoMin() {
        return tempoPadraoMin;
    }
}
