package es.iesluisbraille.desarrollointerfaces.vista.gui;

import es.iesluisbraille.desarrollointerfaces.modelo.Dificultad;

public interface AccionesMenu {
    void iniciarPartida(Dificultad dificultad);

    void cargarPartida();

    void verHistorico();
}
