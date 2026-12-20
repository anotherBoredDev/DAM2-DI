package es.iesluisbraille.desarrollointerfaces;

import es.iesluisbraille.desarrollointerfaces.controlador.ControladorMenu;
import es.iesluisbraille.desarrollointerfaces.logica.GestorJuego;
import es.iesluisbraille.desarrollointerfaces.persistencia.AlmacenamientoHistorico;
import es.iesluisbraille.desarrollointerfaces.persistencia.AlmacenamientoPartida;
import es.iesluisbraille.desarrollointerfaces.vista.consola.LectorConsola;
import es.iesluisbraille.desarrollointerfaces.vista.consola.PartidaConsola;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        AlmacenamientoPartida almacenamientoPartida = new AlmacenamientoPartida();
        AlmacenamientoHistorico almacenamientoHistorico = new AlmacenamientoHistorico();
        GestorJuego gestorJuego = new GestorJuego(almacenamientoPartida, almacenamientoHistorico);
        boolean modoConsola = args.length > 0 && args[0].equals("--consola");

        if (modoConsola) {
            LectorConsola lectorConsola = new LectorConsola();
            PartidaConsola partidaConsola = new PartidaConsola(gestorJuego, lectorConsola);
            partidaConsola.iniciar();
        } else {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            SwingUtilities.invokeLater(() -> {
                ControladorMenu controladorMenu = new ControladorMenu(gestorJuego, almacenamientoHistorico);
                controladorMenu.iniciar();
            });
        }
    }
}