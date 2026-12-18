package es.iesluisbraille.desarrollointerfaces.vista.gui;

import es.iesluisbraille.desarrollointerfaces.modelo.Dificultad;

import javax.swing.*;
import java.awt.*;

public class PanelMenuPrincipal extends JPanel {
    private final JComboBox<Dificultad> comboDificultad;
    private final JButton btnJugar;
    private final JButton btnCargarPartida;
    private final JButton btnHistorico;

    public PanelMenuPrincipal(AccionesMenu accionesMenu) {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0;

        // Titulo
        JLabel lblTitulo = new JLabel("MANSIÓN ZOMBIE");
        lblTitulo.setFont(new Font("sans-serif", Font.BOLD, 24));
        gbc.gridy = 0;
        add(lblTitulo, gbc);

        // Panel Botones
        JPanel panelBotones = new JPanel(new GridLayout(3, 1, 0, 10));

        // Botón Jugar y Selector de dificultad
        JPanel panelNuevaPartida = new JPanel(new BorderLayout(5, 0));
        btnJugar = new JButton("Nueva Partida");
        comboDificultad = new JComboBox<>(Dificultad.values());
        btnJugar.addActionListener(e -> {
            Dificultad d = (Dificultad) comboDificultad.getSelectedItem();
            accionesMenu.iniciarPartida(d);
        });
        panelNuevaPartida.add(btnJugar, BorderLayout.CENTER);
        panelNuevaPartida.add(comboDificultad, BorderLayout.EAST);
        panelBotones.add(panelNuevaPartida);

        // Botón Cargar Partida
        btnCargarPartida = new JButton("Cargar Partida");
        btnCargarPartida.addActionListener(e -> accionesMenu.cargarPartida());
        panelBotones.add(btnCargarPartida);

        // Botón Histórico
        btnHistorico = new JButton("Ver Histórico");
        btnHistorico.addActionListener(e -> accionesMenu.verHistorico());
        panelBotones.add(btnHistorico);

        // Añadir Panel Botones al layout principal
        gbc.gridy = 1;
        add(panelBotones, gbc);
    }
}
