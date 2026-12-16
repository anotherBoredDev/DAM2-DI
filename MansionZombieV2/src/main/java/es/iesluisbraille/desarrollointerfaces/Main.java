package es.iesluisbraille.desarrollointerfaces;

import es.iesluisbraille.desarrollointerfaces.controlador.ControladorGUI;
import es.iesluisbraille.desarrollointerfaces.logica.GestorJuego;
import es.iesluisbraille.desarrollointerfaces.vista.consola.LectorConsola;
import es.iesluisbraille.desarrollointerfaces.vista.consola.PartidaConsola;
import es.iesluisbraille.desarrollointerfaces.vista.gui.VentanaPrincipal;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        GestorJuego gestorJuego = new GestorJuego();
        boolean modoConsola = args.length > 0 && args[0].equals("--consola");

        if (modoConsola) {
            LectorConsola lectorConsola = new LectorConsola();
            PartidaConsola partidaConsola = new PartidaConsola(gestorJuego, lectorConsola);
            partidaConsola.iniciar();
        } else {
            SwingUtilities.invokeLater(() -> {
                ControladorGUI controladorGUI = new ControladorGUI(gestorJuego);
                controladorGUI.iniciar();
            });
        }
    }
}