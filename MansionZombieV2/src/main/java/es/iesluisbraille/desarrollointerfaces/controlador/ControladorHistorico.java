package es.iesluisbraille.desarrollointerfaces.controlador;

import es.iesluisbraille.desarrollointerfaces.modelo.resultados.RegistroPartida;
import es.iesluisbraille.desarrollointerfaces.modelo.resultados.ResultadoPartida;
import es.iesluisbraille.desarrollointerfaces.vista.gui.PanelHistorico;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ControladorHistorico {
    private final List<RegistroPartida> historicoPartidas;
    private PanelHistorico panel;
    private JDialog dialogo;

    ControladorHistorico() {
        this.historicoPartidas = new ArrayList<>();
    }

    public void iniciar(Window padre) {
        panel = new PanelHistorico(this::cambiarFiltroResultado);
        panel.cargarPartidasEnTabla(historicoPartidas);

        configurarVentana(padre);
        dialogo.setVisible(true);
    }

    public void configurarVentana(Window padre) {
        dialogo = new JDialog(padre, "Mansion Zombie - Historial Partidas", Dialog.ModalityType.APPLICATION_MODAL);
        dialogo.setLayout(new BorderLayout());
        dialogo.add(panel, BorderLayout.CENTER);
        dialogo.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        dialogo.pack();
        dialogo.setSize(padre.getWidth(), padre.getHeight());
        dialogo.setLocation(new Point(padre.getX() + 20, padre.getY() + 20));
    }

    private void cambiarFiltroResultado(ResultadoPartida resultadoPartida) {
        List<RegistroPartida> filtrada = historicoPartidas.stream()
                .filter(p -> resultadoPartida == null || p.resultado() == resultadoPartida)
                .toList();
    }
}
