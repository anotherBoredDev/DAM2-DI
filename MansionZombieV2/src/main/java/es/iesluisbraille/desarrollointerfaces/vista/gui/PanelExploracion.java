package es.iesluisbraille.desarrollointerfaces.vista.gui;

import javax.swing.*;
import java.awt.*;

public class PanelExploracion extends JPanel {
    private JTextField txtPuntosVida;
    private JTextField txtCantProtecciones;
    private JTextField txtCantArmas;
    private JTextField txtTieneBotiquin;
    private JTextField txtIntentosBusqueda;

    private JTextField txtNumHabitacion;
    private JTextField txtCantZombies;

    private JButton btnLuchar;
    private JButton btnCurar;
    private JButton btnBuscar;
    private JButton btnAvanzar;

    private JButton btnGuardar;

    public PanelExploracion() {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(0, 10, 20, 10));

        // Paneles principales
        JPanel panelEstadisticas = new JPanel(new GridBagLayout());
        JPanel panelHabitacionYAcciones = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.NONE;

        String[] etiquetasEstadisticas = {
                "Puntos de vida:",
                "Cantidad de protecciones:",
                "Cantidad de armas:",
                "Botiquín:",
                "Intentos de búsqueda:"
        };

        JTextField[] camposEstadisticas = {
                txtPuntosVida = crearCampoEstadistica("0"),
                txtCantProtecciones = crearCampoEstadistica("0"),
                txtCantArmas = crearCampoEstadistica("0"),
                txtTieneBotiquin = crearCampoEstadistica("No"),
                txtIntentosBusqueda = crearCampoEstadistica("0"),
        };

        // Elementos Panel Estadísticas Jugador
        crearEstadisticas(etiquetasEstadisticas, camposEstadisticas, panelEstadisticas, gbc);

        // Añadir elementos al panel principal
        add(panelEstadisticas, BorderLayout.WEST);
    }

    private void crearEstadisticas(String[] etiquetas, JTextField[] campos, JPanel panel, GridBagConstraints gbc) {
        for (int i = 0; i < etiquetas.length; i++) {
            JLabel label = new JLabel(etiquetas[i]);
            label.setFont(getFont().deriveFont(Font.BOLD));

            gbc.gridy = i;

            gbc.gridx = 0;
            gbc.anchor = GridBagConstraints.WEST; // Pegar a la izquierda la columna de JLabel
            gbc.weightx = 1.0; // Empujar a la derecha el espacio sobrante
            panel.add(label, gbc);

            gbc.gridx = 1;
            gbc.anchor = GridBagConstraints.EAST; // Pegar a la derecha la columna de JTextField
            gbc.weightx = 0.0;
            panel.add(campos[i], gbc);
        }

        gbc.gridx = 0;
        gbc.gridy = etiquetas.length;
        gbc.gridwidth = 2;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.VERTICAL;
        panel.add(Box.createVerticalGlue(), gbc);

    }

    private JTextField crearCampoEstadistica(String texto) {
        JTextField tf = new JTextField(texto, 2);
        tf.setEditable(false);
        tf.setHorizontalAlignment(JTextField.CENTER);
        return tf;
    }
}
