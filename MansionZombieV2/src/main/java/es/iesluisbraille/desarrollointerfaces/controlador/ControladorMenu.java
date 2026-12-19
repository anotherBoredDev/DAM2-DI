package es.iesluisbraille.desarrollointerfaces.controlador;

import es.iesluisbraille.desarrollointerfaces.logica.GestorJuego;
import es.iesluisbraille.desarrollointerfaces.modelo.Dificultad;
import es.iesluisbraille.desarrollointerfaces.persistencia.AlmacenamientoHistorico;
import es.iesluisbraille.desarrollointerfaces.vista.gui.AccionesMenu;
import es.iesluisbraille.desarrollointerfaces.vista.gui.VentanaPrincipal;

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
        // TODO: implementar carga de partida
        System.out.println("Cargar partida");
    }

    @Override
    public void verHistorico() {
        ControladorHistorico controladorHistorico = new ControladorHistorico(almacenamientoHistorico);
        controladorHistorico.iniciar(vista);
    }
}
