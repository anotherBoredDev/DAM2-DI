package es.iesluisbraille.desarrollointerfaces.vista.gui;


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
        contenedorPantallas.add(panelExploracion, "EXPLORACION");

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
