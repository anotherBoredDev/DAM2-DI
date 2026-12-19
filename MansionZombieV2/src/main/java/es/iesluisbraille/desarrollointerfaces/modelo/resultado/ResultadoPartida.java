package es.iesluisbraille.desarrollointerfaces.modelo.resultado;

public enum ResultadoPartida {
    VICTORIA("Victoria"),
    DERROTA("Derrota");

    private final String etiqueta;

    ResultadoPartida(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
