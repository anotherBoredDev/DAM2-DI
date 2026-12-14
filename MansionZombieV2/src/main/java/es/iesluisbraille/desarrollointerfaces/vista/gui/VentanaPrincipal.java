package es.iesluisbraille.desarrollointerfaces.vista.gui;

import es.iesluisbraille.desarrollointerfaces.logica.GestorJuego;

import javax.swing.*;

public class VentanaPrincipal extends JFrame {
    private final GestorJuego gestorJuego;

    public VentanaPrincipal(GestorJuego gestorJuego) {
        this.gestorJuego = gestorJuego;
    }
}
