package es.iesluisbraille.desarrollointerfaces.vista.gui;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

public class PanelCombate extends JPanel {
    private JTextField txtPuntosVida;
    private JTextField txtPuntosAtaque;
    private JTextField txtZombieVida;
    private JTextField txtZombieAtaque;
    private JTextArea txaReporteCombate;

    private JButton btnLuchar;
    private JButton btnTerminar;
    private JLabel lblResultado;
    private ImageIcon iconoTrofeo;
    private ImageIcon iconoCalavera;

    public PanelCombate(AccionesCombate acciones) {
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(crearPanelEstado(), BorderLayout.WEST);
        add(crearPanelBotones(), BorderLayout.EAST);

        conectarEventos(acciones);
    }

    private JPanel crearPanelEstado() {
        JPanel panel = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        Insets insetsPredeterminado = new Insets(0, 0, 20, 10);
        gbc.insets = insetsPredeterminado;
        gbc.fill = GridBagConstraints.NONE;

        // Elementos Panel Estadísticas Jugador
        String[] etiquetas = {
                "Superviviente PV:",
                "Superviviente ATK:",
                "Zombie PV:",
                "Zombie ATK:",
        };

        JTextField[] campos = {
                txtPuntosVida = crearCampoEstadistica("0"),
                txtPuntosAtaque = crearCampoEstadistica("0"),
                txtZombieVida = crearCampoEstadistica("0"),
                txtZombieAtaque = crearCampoEstadistica("No"),
        };

        // Construir elementos del panel
        for (int i = 0; i < etiquetas.length / 2; i++) {
            gbc.insets = insetsPredeterminado; // Reiniciar separación a la predeterminada al pasar a la siguiente fila
            for (int j = 0; j < etiquetas.length / 2; j++) {
                JLabel label = new JLabel(etiquetas[i * 2 + j]);
                label.setFont(getFont().deriveFont(Font.BOLD));

                gbc.gridy = i;

                gbc.gridx = j * 2;
                gbc.anchor = GridBagConstraints.WEST; // Pegar a la izquierda la columna de JLabel
                gbc.weightx = 1.0; // Empujar a la derecha el espacio sobrante
                panel.add(label, gbc);
                gbc.insets = insetsPredeterminado;

                gbc.gridx += 1;
                gbc.anchor = GridBagConstraints.EAST; // Pegar a la derecha la columna de JTextField
                gbc.weightx = 0.0;
                panel.add(campos[i * 2 + j], gbc);
                gbc.insets = new Insets(0, 10, 20, 10); // Añadir separación extra a la izquierda para el siguiente par de Label - Boton
            }
        }

        gbc.insets = new Insets(0, 0, 0, 10); // Margen de 10px a la derecha para que esté alineado
        gbc.gridx = 0;
        gbc.gridy++;
        gbc.gridwidth = 4;
        gbc.weighty = 1.0;
        gbc.anchor = GridBagConstraints.SOUTH;
        gbc.fill = GridBagConstraints.BOTH;

        txaReporteCombate = new JTextArea();
        txaReporteCombate.setEditable(false);

        panel.add(txaReporteCombate, gbc);

        return panel;
    }

    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(0, 0, 10, 0);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.gridy = 0;

        btnLuchar = new JButton("Luchar");
        btnLuchar.setPreferredSize(new Dimension(150, btnLuchar.getPreferredSize().height));
        panel.add(btnLuchar, gbc);

        gbc.gridy++;
        btnTerminar = new JButton("Terminar");
        btnTerminar.setVisible(false);
        panel.add(btnTerminar, gbc);

        // Espacio intermedio
        gbc.gridy++;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.VERTICAL;
        panel.add(Box.createVerticalGlue(), gbc);

        gbc.gridy++;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.SOUTH;
        lblResultado = new JLabel();
        lblResultado.setVisible(false);
        panel.add(lblResultado, gbc);

        iconoTrofeo = cargarImagen("/images/trophy.png", 150, 150);
        iconoCalavera = cargarImagen("/images/skull.png", 150, 150);

        return panel;
    }

    private void conectarEventos(AccionesCombate acciones) {
        btnLuchar.addActionListener(e -> acciones.atacar());
        btnTerminar.addActionListener(e -> acciones.terminar());
    }

    private JTextField crearCampoEstadistica(String texto) {
        JTextField tf = new JTextField(texto, 3);
        tf.setEditable(false);
        tf.setHorizontalAlignment(JTextField.CENTER);
        return tf;
    }

    private ImageIcon cargarImagen(String ruta, int ancho, int alto) {
        URL recurso = getClass().getResource(ruta);
        if (recurso == null) {
            System.err.println("No se ha podido localizar el recurso");
            return null;
        }
        try {
            BufferedImage original = ImageIO.read(recurso);
            Image escalada = original.getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
            return new ImageIcon(escalada);
        } catch (IOException e) {
            System.err.println("Error al leer la imagen: " + e.getLocalizedMessage());
            return null;
        }
    }

    public void actualizarEstado(int vida, int ataque, int zombieVida, int zombieAtaque) {
        txtPuntosVida.setText(String.valueOf(vida));
        txtPuntosAtaque.setText(String.valueOf(ataque));
        txtZombieVida.setText(String.valueOf(zombieVida));
        txtZombieAtaque.setText(String.valueOf(zombieAtaque));
    }

    public void mostrarMensaje(String mensaje) {
        txaReporteCombate.append(mensaje);
        txaReporteCombate.append("\n");
    }

    public void mostrarFinCombate(boolean victoria) {
        btnLuchar.setEnabled(false);
        btnTerminar.setVisible(true);
        if (victoria) {
            lblResultado.setIcon(iconoTrofeo);
        } else {
            lblResultado.setIcon(iconoCalavera);
        }
        lblResultado.setVisible(true);
    }
}
