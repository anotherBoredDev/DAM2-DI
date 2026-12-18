package es.iesluisbraille.desarrollointerfaces.controlador;

import es.iesluisbraille.desarrollointerfaces.logica.GestorJuego;
import es.iesluisbraille.desarrollointerfaces.modelo.Dificultad;
import es.iesluisbraille.desarrollointerfaces.vista.gui.AccionesExploracion;
import es.iesluisbraille.desarrollointerfaces.vista.gui.AccionesMenu;
import es.iesluisbraille.desarrollointerfaces.vista.gui.VentanaPrincipal;

public class ControladorMenu implements AccionesMenu {
    private final GestorJuego gestorJuego;
    private final VentanaPrincipal vista;

    public ControladorMenu(GestorJuego gestorJuego) {
        this.gestorJuego = gestorJuego;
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
        // TODO: implementar carga de partida
        System.out.println("Cargar partida");
    }

    @Override
    public void verHistorico() {
        // TODO: implementar vista del histórico de partidas
        System.out.println("Mostrar pantalla histórico");
    }
}
