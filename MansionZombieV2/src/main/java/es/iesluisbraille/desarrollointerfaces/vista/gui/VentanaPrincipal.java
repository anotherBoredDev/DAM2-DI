package es.iesluisbraille.desarrollointerfaces.vista.gui;


import es.iesluisbraille.desarrollointerfaces.modelo.EstadoJuego;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {
    private final CardLayout cardLayout;
    private final JPanel contenedorPantallas;

    private PanelMenuPrincipal panelMenu;
    private PanelExploracion panelExploracion;

    public VentanaPrincipal(AccionesMenu accionesMenu, AccionesExploracion accionesExploracion) {
        cardLayout = new CardLayout();
        contenedorPantallas = new JPanel(cardLayout);

        panelMenu = new PanelMenuPrincipal(accionesMenu);
        panelExploracion = new PanelExploracion(accionesExploracion);

        contenedorPantallas.add(panelMenu, "MENU");
        contenedorPantallas.add(panelExploracion, EstadoJuego.EXPLORACION.name());
        add(contenedorPantallas);
        configurarVentana();
    }

    public void mostrarExploracion() {
        cardLayout.show(contenedorPantallas, EstadoJuego.EXPLORACION.name());
    }

    public void actualizarBotonesExploracion(EstadoJuego estado) {
        panelExploracion.actualizarBotones(estado);
    }

    public void actualizarEstadisticasExploracion(int vida, int protecciones, int armas, boolean botiquin, int busquedas) {
        panelExploracion.actualizarEstadisticasSuperviviente(vida, protecciones, armas, botiquin, busquedas);
    }

    public void actualizarHabitacionExploracion( int numHabitacion, int maxHabitacion, int zombies) {
        panelExploracion.actualizarDatosHabitacion(numHabitacion, maxHabitacion, zombies);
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
