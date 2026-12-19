package es.iesluisbraille.desarrollointerfaces.modelo.resultados;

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
