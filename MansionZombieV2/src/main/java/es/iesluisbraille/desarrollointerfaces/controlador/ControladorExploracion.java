package es.iesluisbraille.desarrollointerfaces.controlador;

import es.iesluisbraille.desarrollointerfaces.logica.GestorJuego;
import es.iesluisbraille.desarrollointerfaces.modelo.entidades.Superviviente;
import es.iesluisbraille.desarrollointerfaces.vista.gui.AccionesExploracion;
import es.iesluisbraille.desarrollointerfaces.vista.gui.PanelExploracion;

import javax.swing.*;
import java.awt.*;

public class ControladorExploracion implements AccionesExploracion {
    private GestorJuego gestorJuego;
    private PanelExploracion panel;
    private JDialog dialogo;

    public ControladorExploracion(GestorJuego gestorJuego) {
        this.gestorJuego = gestorJuego;
    }

    public void iniciar(Window padre) {
        panel = new PanelExploracion(this);
        actualizarDatos();

        configurarVentana(padre);
        dialogo.setVisible(true);
    }

    public void configurarVentana(Window padre) {
        dialogo = new JDialog(padre, "Mansion Zombie - Exploración", Dialog.ModalityType.APPLICATION_MODAL);
        dialogo.setLayout(new BorderLayout());
        dialogo.add(panel, BorderLayout.CENTER);
        dialogo.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        dialogo.pack();
        dialogo.setSize(padre.getWidth(), padre.getHeight());
        dialogo.setLocation(new Point(padre.getX() + 20, padre.getY() + 20));
    }

    public void actualizarDatos() {
        Superviviente superviviente = gestorJuego.getSuperviviente();
        int busquedasRestantes = gestorJuego.getIntentosBusquedaEnHabitacionActual();

        panel.actualizarBotones(gestorJuego.getEstado(), superviviente.getTieneBotiquin(), busquedasRestantes > 0);
        panel.actualizarEstadisticasSuperviviente(
                superviviente.getVida(),
                superviviente.getCantidadProtecciones(),
                superviviente.getCantidadArmas(),
                superviviente.getTieneBotiquin(),
                busquedasRestantes
        );
        panel.actualizarDatosHabitacion(
                gestorJuego.getHabitacionActualIndex(),
                gestorJuego.getCantidadHabitaciones(),
                gestorJuego.getCantidadZombiesEnHabitacionActual()
        );
    }

    @Override
    public void luchar() {
        ControladorCombate controlador = new ControladorCombate(gestorJuego);
        controlador.iniciar(dialogo);
        actualizarDatos();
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
}
