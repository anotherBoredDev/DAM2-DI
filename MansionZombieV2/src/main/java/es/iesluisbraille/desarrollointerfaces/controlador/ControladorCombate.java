package es.iesluisbraille.desarrollointerfaces.controlador;

import es.iesluisbraille.desarrollointerfaces.logica.GestorJuego;
import es.iesluisbraille.desarrollointerfaces.modelo.EstadoJuego;
import es.iesluisbraille.desarrollointerfaces.modelo.entidades.Superviviente;
import es.iesluisbraille.desarrollointerfaces.modelo.entidades.Zombie;
import es.iesluisbraille.desarrollointerfaces.modelo.resultados.ReporteAtaque;
import es.iesluisbraille.desarrollointerfaces.vista.gui.AccionesCombate;
import es.iesluisbraille.desarrollointerfaces.vista.gui.PanelCombate;

import javax.swing.*;
import java.awt.*;

public class ControladorCombate implements AccionesCombate {
    private final GestorJuego gestorJuego;
    private final Superviviente superviviente;
    private final Zombie zombieEnemigo;
    private int ronda;

    private PanelCombate panel;
    private JDialog dialogo;

    public ControladorCombate(GestorJuego gestorJuego) {
        this.gestorJuego = gestorJuego;
        this.superviviente = gestorJuego.getSuperviviente();
        this.zombieEnemigo = gestorJuego.getZombiesEnHabitacionActual().getFirst();
        this.ronda = 0;
    }

    public void iniciar(Window padre) {
        panel = new PanelCombate(this);
        actualizarDatos();

        configurarVentana(padre);
        dialogo.setVisible(true);
    }

    public void configurarVentana(Window padre) {
        dialogo = new JDialog(padre, "Mansion Zombie - Combate", Dialog.ModalityType.APPLICATION_MODAL);
        dialogo.setLayout(new BorderLayout());
        dialogo.add(panel, BorderLayout.CENTER);
        dialogo.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        dialogo.pack();
        dialogo.setSize(padre.getWidth(), padre.getHeight());
        dialogo.setLocation(new Point(padre.getX() + 20, padre.getY() + 20));
    }

    private void actualizarDatos() {
        panel.actualizarEstado(superviviente.getVida(), superviviente.getFuerza(), zombieEnemigo.getVida(), zombieEnemigo.getFuerza());
    }

    private void mostrarReporteAtaque(ReporteAtaque reporte) {
        StringBuilder mensaje = new StringBuilder();
        mensaje.append(String.format(">>>> RONDA %d:%n", ronda));
        mensaje.append(String.format("> El superviviente ataca con %d de daño.%n", reporte.danioSuperviviente()));
        if (!reporte.enemigoDerrotado()) {
            mensaje.append(String.format("> El zombie ataca con %d de daño.%n", reporte.danioEnemigo()));
        }
        panel.mostrarMensaje(mensaje.toString());
    }

    @Override
    public void atacar() {
        ReporteAtaque reporte = gestorJuego.ejecutarTurnoAtaque();
        EstadoJuego estado = gestorJuego.getEstado();
        ronda++;

        actualizarDatos();
        mostrarReporteAtaque(reporte);

        if (reporte.enemigoDerrotado() || estado != EstadoJuego.COMBATE) {
            panel.mostrarFinCombate(reporte.enemigoDerrotado() || estado == EstadoJuego.EXPLORACION);
        }
    }

    @Override
    public void terminar() {
        dialogo.dispose();
    }
}
