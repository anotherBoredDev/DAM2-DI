package es.iesluisbraille.desarrollointerfaces.controlador;

import es.iesluisbraille.desarrollointerfaces.modelo.resultado.RegistroPartida;
import es.iesluisbraille.desarrollointerfaces.modelo.resultado.ResultadoPartida;
import es.iesluisbraille.desarrollointerfaces.persistencia.AlmacenamientoHistorico;
import es.iesluisbraille.desarrollointerfaces.vista.gui.PanelHistorico;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ControladorHistorico {
    private final AlmacenamientoHistorico almacenamientoHistorico;
    private final List<RegistroPartida> historicoPartidas;
    private PanelHistorico panel;
    private JDialog dialogo;

    ControladorHistorico(AlmacenamientoHistorico almacenamientoHistorico) {
        this.almacenamientoHistorico = almacenamientoHistorico;
        this.historicoPartidas = cargarHistorico();
    }

    private List<RegistroPartida> cargarHistorico() {
        try {
            return almacenamientoHistorico.cargarRegistros();
        } catch (IOException e) {
            System.err.println(e.getLocalizedMessage());
            JOptionPane.showMessageDialog(panel, "No se han podido cargar las partidas", "Error cargando partidas", JOptionPane.ERROR_MESSAGE);
        }
        
        return new ArrayList<>();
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
        panel.cargarPartidasEnTabla(filtrada);
    }
}
