package es.iesluisbraille.desarrollointerfaces.vista.gui;


import es.iesluisbraille.desarrollointerfaces.modelo.EstadoJuego;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private final CardLayout cardLayout;
    private final JPanel contenedorPantallas;

    public VentanaPrincipal(AccionesMenu accionesMenu) {
        cardLayout = new CardLayout();
        contenedorPantallas = new JPanel(cardLayout);

        PanelMenuPrincipal panelMenu = new PanelMenuPrincipal(accionesMenu);
        PanelExploracion panelExploracion = new PanelExploracion();

        contenedorPantallas.add(panelMenu, "MENU");
        contenedorPantallas.add(panelExploracion, EstadoJuego.EXPLORACION.name());
        add(contenedorPantallas);
        configurarVentana();
    }

    public void mostrarExploracion() {
        cardLayout.show(contenedorPantallas, EstadoJuego.EXPLORACION.name());
    }

    private void configurarVentana() {
        setTitle("Mansion Zombie");
        getContentPane().setPreferredSize(new Dimension(600, 400));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        pack();
        setMinimumSize(getSize());
        setLocationRelativeTo(null);
    }
}
