package es.iesluisbraille.desarrollointerfaces.controlador;

import es.iesluisbraille.desarrollointerfaces.excepciones.PartidaNoEncontradaException;
import es.iesluisbraille.desarrollointerfaces.logica.GestorJuego;
import es.iesluisbraille.desarrollointerfaces.modelo.Dificultad;
import es.iesluisbraille.desarrollointerfaces.persistencia.AlmacenamientoHistorico;
import es.iesluisbraille.desarrollointerfaces.vista.gui.AccionesMenu;
import es.iesluisbraille.desarrollointerfaces.vista.gui.VentanaPrincipal;

import javax.swing.*;
import java.io.IOException;

public class ControladorMenu implements AccionesMenu {
    private final GestorJuego gestorJuego;
    private final AlmacenamientoHistorico almacenamientoHistorico;
    private final VentanaPrincipal vista;

    public ControladorMenu(GestorJuego gestorJuego, AlmacenamientoHistorico almacenamientoHistorico) {
        this.gestorJuego = gestorJuego;
        this.almacenamientoHistorico = almacenamientoHistorico;
        this.vista = new VentanaPrincipal(this);
    }

    public void iniciar() {
        vista.setVisible(true);
    }

    // Acciones del menú
    @Override
    public void iniciarPartida(Dificultad dificultad) {
        ControladorExploracion controladorExploracion = new ControladorExploracion(gestorJuego);
        gestorJuego.iniciarJuego(dificultad);
        System.out.println("LOG: Partida cargada en dificultad " + dificultad);
        controladorExploracion.iniciar(vista);
    }

    @Override
    public void cargarPartida() {
        try {
            gestorJuego.cargarJuego();
            ControladorExploracion controladorExploracion = new ControladorExploracion(gestorJuego);
            controladorExploracion.iniciar(vista);
        } catch (PartidaNoEncontradaException e) {
            JOptionPane.showMessageDialog(vista, e.getMessage(), "Mansión Zombie", JOptionPane.INFORMATION_MESSAGE);
        } catch (ClassNotFoundException e) {
            String mensaje = """
                    El archivo de guardado está corrupto o
                    no se ha podido leer correctamente.
                    """.stripIndent();
            JOptionPane.showMessageDialog(vista, mensaje, "Mansión Zombie - Error", JOptionPane.ERROR_MESSAGE);
            System.err.println(e.getMessage());
        } catch (IOException e) {
            String mensaje = """
                    No se ha podido acceder
                    al archivo de guardado
                    """.stripIndent();
            JOptionPane.showMessageDialog(vista, mensaje, "Mansión Zombie - Error", JOptionPane.ERROR_MESSAGE);
            System.err.println(e.getMessage());
        }
    }

    @Override
    public void verHistorico() {
        ControladorHistorico controladorHistorico = new ControladorHistorico(almacenamientoHistorico);
        controladorHistorico.iniciar(vista);
    }
}
