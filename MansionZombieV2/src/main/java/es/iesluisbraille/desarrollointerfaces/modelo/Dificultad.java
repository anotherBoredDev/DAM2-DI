package es.iesluisbraille.desarrollointerfaces.modelo;

public enum Dificultad {
    FACIL("Fácil"),
    NORMAL("Normal"),
    DIFICIL("Difícil");

    private final String etiqueta;

    Dificultad(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
