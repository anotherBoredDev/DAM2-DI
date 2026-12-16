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
