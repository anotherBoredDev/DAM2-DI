package es.iesluisbraille.desarrollointerfaces;

import es.iesluisbraille.desarrollointerfaces.controlador.ControladorMenu;
import es.iesluisbraille.desarrollointerfaces.logica.GestorJuego;
import es.iesluisbraille.desarrollointerfaces.persistencia.AlmacenamientoHistorico;
import es.iesluisbraille.desarrollointerfaces.vista.consola.LectorConsola;
import es.iesluisbraille.desarrollointerfaces.vista.consola.PartidaConsola;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        AlmacenamientoHistorico almacenamientoHistorico = new AlmacenamientoHistorico();
        GestorJuego gestorJuego = new GestorJuego(almacenamientoHistorico);
        boolean modoConsola = args.length > 0 && args[0].equals("--consola");

        if (modoConsola) {
            LectorConsola lectorConsola = new LectorConsola();
            PartidaConsola partidaConsola = new PartidaConsola(gestorJuego, lectorConsola);
            partidaConsola.iniciar();
        } else {
            SwingUtilities.invokeLater(() -> {
                ControladorMenu controladorMenu = new ControladorMenu(gestorJuego, almacenamientoHistorico);
                controladorMenu.iniciar();
            });
        }
    }
}