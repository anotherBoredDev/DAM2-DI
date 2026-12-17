package es.iesluisbraille.desarrollointerfaces.controlador;

import es.iesluisbraille.desarrollointerfaces.logica.GestorJuego;
import es.iesluisbraille.desarrollointerfaces.modelo.Dificultad;
import es.iesluisbraille.desarrollointerfaces.modelo.entidades.Superviviente;
import es.iesluisbraille.desarrollointerfaces.vista.gui.AccionesExploracion;
import es.iesluisbraille.desarrollointerfaces.vista.gui.AccionesMenu;
import es.iesluisbraille.desarrollointerfaces.vista.gui.VentanaPrincipal;

public class ControladorGUI implements AccionesMenu, AccionesExploracion {
    private GestorJuego gestorJuego;
    private VentanaPrincipal vista;

    public ControladorGUI(GestorJuego gestorJuego) {
        this.gestorJuego = gestorJuego;
        this.vista = new VentanaPrincipal(this, this);
    }

    public void iniciar() {
        vista.setVisible(true);
    }

    // Acciones del menú
    @Override
    public void iniciarPartida(Dificultad dificultad) {
        gestorJuego.iniciarJuego(dificultad);
        vista.mostrarExploracion();
        actualizarVistaExploracion();
        System.out.println("LOG: Partida cargada en dificultad " + dificultad);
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

    // Acciones del panel de exploración
    @Override
    public void luchar() {
        // TODO: Implementar método de luchar. Abrir panel de combate
    }

    @Override
    public void curarse() {
        // TODO: Llamar a gameManager para intentar curar al superviviente
    }

    @Override
    public void buscar() {
        // TODO: Llamar a gameManager para ejecutar una búsqueda
    }

    @Override
    public void avanzar() {
        // TODO: Llamar a gameManager para avanzar de habitación
    }

    @Override
    public void guardar() {
        // TODO: Implementar guardado de partida
    }

    public void actualizarVistaExploracion() {
        Superviviente superviviente = gestorJuego.getSuperviviente();

        vista.actualizarBotonesExploracion(gestorJuego.getEstado());
        vista.actualizarEstadisticasExploracion(
                superviviente.getVida(),
                superviviente.getCantidadProtecciones(),
                superviviente.getCantidadArmas(),
                superviviente.getTieneBotiquin(),
                gestorJuego.getIntentosBusquedaEnHabitacionActual()
        );
        vista.actualizarHabitacionExploracion(
                gestorJuego.getHabitacionActualIndex(),
                gestorJuego.getCantidadHabitaciones(),
                gestorJuego.getCantidadZombiesEnHabitacionActual()
        );
    }
}
