package es.iesluisbraille.desarrollointerfaces.vista.gui;

import es.iesluisbraille.desarrollointerfaces.modelo.EstadoJuego;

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

    public PanelExploracion(AccionesExploracion acciones) {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(crearPanelEstadisticas(), BorderLayout.WEST);
        add(crearPanelHabitacionYAcciones(), BorderLayout.EAST);
        add(crearPanelOpciones(), BorderLayout.SOUTH);

        conectarEventos(acciones);
    }

    private JPanel crearPanelEstadisticas() {
        JPanel panel = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 0, 20, 10);
        gbc.fill = GridBagConstraints.NONE;

        // Elementos Panel Estadísticas Jugador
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

        crearEstadisticas(etiquetasEstadisticas, camposEstadisticas, panel, gbc);
        return panel;
    }

    private JPanel crearPanelHabitacionYAcciones() {
        JPanel panel = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 10, 20, 0);
        gbc.fill = GridBagConstraints.NONE;

        String[] etiquetasHabitacion = {
                "Habitación actual:",
                "Zombies:"
        };

        JTextField[] camposHabitacion = {
                txtNumHabitacion = crearCampoEstadistica("0/0"),
                txtCantZombies = crearCampoEstadistica("0")
        };

        crearEstadisticas(etiquetasHabitacion, camposHabitacion, panel, gbc);

        // Valores específicos para los botones
        gbc.insets = new Insets(10, 20, 0, 0);
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.weighty = 0;

        // Botones de acción
        gbc.gridy++;
        btnLuchar = new JButton("Luchar");
        panel.add(btnLuchar, gbc);

        gbc.gridy++;
        btnCurar = new JButton("Curarse");
        panel.add(btnCurar, gbc);

        gbc.gridy++;
        btnBuscar = new JButton("Buscar");
        panel.add(btnBuscar, gbc);

        gbc.gridy++;
        btnAvanzar = new JButton("Avanzar");
        panel.add(btnAvanzar, gbc);

        return panel;
    }

    private JPanel crearPanelOpciones() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));

        btnGuardar = new JButton("Guardar");
        panel.add(btnGuardar);

        return panel;
    }

    private void conectarEventos(AccionesExploracion acciones) {
        btnLuchar.addActionListener(e -> acciones.luchar());
        btnCurar.addActionListener(e -> acciones.curarse());
        btnBuscar.addActionListener(e -> acciones.buscar());
        btnAvanzar.addActionListener(e -> acciones.avanzar());
        btnGuardar.addActionListener(e -> acciones.guardar());
    }

    private JTextField crearCampoEstadistica(String texto) {
        JTextField tf = new JTextField(texto, 3);
        tf.setEditable(false);
        tf.setHorizontalAlignment(JTextField.CENTER);
        return tf;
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

    public void actualizarBotones(EstadoJuego estado) {
        if (estado == EstadoJuego.COMBATE) {
            btnLuchar.setEnabled(true);
            btnCurar.setEnabled(false);
            btnBuscar.setEnabled(false);
            btnAvanzar.setEnabled(false);
        } else if (estado == EstadoJuego.EXPLORACION) {
            btnLuchar.setEnabled(false);
            btnCurar.setEnabled(true);
            btnBuscar.setEnabled(true);
            btnAvanzar.setEnabled(true);
        }
    }

    public void actualizarEstadisticasSuperviviente(int vida, int protecciones, int armas, boolean botiquin, int busquedas) {
        txtPuntosVida.setText(String.valueOf(vida));
        txtCantProtecciones.setText(String.valueOf(protecciones));
        txtCantArmas.setText(String.valueOf(armas));
        txtTieneBotiquin.setText(botiquin ? "Sí" : "No");
        txtIntentosBusqueda.setText(String.valueOf(busquedas));
    }

    public void actualizarDatosHabitacion(int numHabitacion, int maxHabitacion, int zombies) {
        txtNumHabitacion.setText((numHabitacion + 1) + "/" + maxHabitacion);
        txtCantZombies.setText(String.valueOf(zombies));
    }
}
