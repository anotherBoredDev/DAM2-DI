package es.iesluisbraille.desarrollointerfaces.vista.gui;

import es.iesluisbraille.desarrollointerfaces.logica.GestorJuego;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {
    private final GestorJuego gestorJuego;

    private final CardLayout cardLayout;
    private final JPanel contenedorPantallas;

    public VentanaPrincipal(GestorJuego gestorJuego) {
        this.gestorJuego = gestorJuego;
        cardLayout = new CardLayout();
        contenedorPantallas = new JPanel(cardLayout);

        PanelMenuPrincipal panelMenu = new PanelMenuPrincipal();
        PanelJuego panelJuego = new PanelJuego();

        contenedorPantallas.add(panelMenu, "MENU");
        contenedorPantallas.add(panelJuego, "JUEGO");

        add(contenedorPantallas);
        configurarVentana();
    }

    public void mostrarJuego() {
        cardLayout.show(contenedorPantallas, "JUEGO");
    }

    private void configurarVentana() {
        setTitle("Mansion Zombie");
        getContentPane().setPreferredSize(new Dimension(800, 400));
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        pack();
        setLocationRelativeTo(null);
    }
}
