package es.iesluisbraille.desarrollointerfaces.controlador;

import es.iesluisbraille.desarrollointerfaces.logica.GestorJuego;
import es.iesluisbraille.desarrollointerfaces.modelo.EstadoJuego;
import es.iesluisbraille.desarrollointerfaces.modelo.entidad.Superviviente;
import es.iesluisbraille.desarrollointerfaces.modelo.resultado.ResultadoBusqueda;
import es.iesluisbraille.desarrollointerfaces.modelo.resultado.ResultadoPartida;
import es.iesluisbraille.desarrollointerfaces.util.Dado;
import es.iesluisbraille.desarrollointerfaces.vista.gui.AccionesExploracion;
import es.iesluisbraille.desarrollointerfaces.vista.gui.PanelExploracion;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.util.function.Function;
import java.util.function.IntFunction;

public class ControladorExploracion implements AccionesExploracion {
    private final GestorJuego gestorJuego;
    private PanelExploracion panel;
    private JDialog dialogo;

    public ControladorExploracion(GestorJuego gestorJuego) {
        this.gestorJuego = gestorJuego;
    }

    public void iniciar(Window padre) {
        panel = new PanelExploracion(this);
        actualizarDatos();

        configurarVentana(padre);
        dialogo.setVisible(true);
    }

    public void configurarVentana(Window padre) {
        dialogo = new JDialog(padre, "Mansion Zombie - Exploración", Dialog.ModalityType.APPLICATION_MODAL);
        dialogo.setLayout(new BorderLayout());
        dialogo.add(panel, BorderLayout.CENTER);
        dialogo.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);

        dialogo.pack();
        dialogo.setSize(padre.getWidth(), padre.getHeight());
        dialogo.setLocation(new Point(padre.getX() + 20, padre.getY() + 20));
    }

    public void actualizarDatos() {
        Superviviente superviviente = gestorJuego.getSuperviviente();
        int busquedasRestantes = gestorJuego.getIntentosBusquedaEnHabitacionActual();

        panel.actualizarBotones(gestorJuego.getEstado(), superviviente.getTieneBotiquin(), busquedasRestantes > 0);
        panel.actualizarEstadisticasSuperviviente(
                superviviente.getVida(),
                superviviente.getCantidadProtecciones(),
                superviviente.getCantidadArmas(),
                superviviente.getTieneBotiquin(),
                busquedasRestantes
        );
        panel.actualizarDatosHabitacion(
                gestorJuego.getNumeroHabitacionActual(),
                gestorJuego.getCantidadHabitaciones(),
                gestorJuego.getCantidadZombiesEnHabitacionActual()
        );
    }

    private void comprobarFinDelJuego() {
        EstadoJuego estado = gestorJuego.getEstado();
        if (estado == EstadoJuego.VICTORIA) {
            String mensaje = """
                    Abres la ultima puerta y...
                    ¡Enhorabuena, has escapado de la
                    mansión zombie!
                    """.stripIndent();
            JOptionPane.showMessageDialog(panel, mensaje, "Mansion Zombie - Fin de partida", JOptionPane.INFORMATION_MESSAGE);

            try {
                gestorJuego.finalizarPartida(ResultadoPartida.VICTORIA);
            } catch (IOException e) {
                String error = String.format(
                        """
                        Se ha producido un error al
                        registrar la partida.
                        %s
                        """.stripIndent(), e.getLocalizedMessage());
                JOptionPane.showMessageDialog(panel, error, "Error al registrar partida", JOptionPane.ERROR_MESSAGE);
            }

            dialogo.dispose();
        } else if (estado == EstadoJuego.DERROTA) {
            String mensaje = """
                    Has muerto... Ahora eres
                    parte de la mansión.
                    """.stripIndent();
            JOptionPane.showMessageDialog(panel, mensaje, "Mansion Zombie - Fin de partida", JOptionPane.INFORMATION_MESSAGE);

            try {
                gestorJuego.finalizarPartida(ResultadoPartida.DERROTA);
            } catch (IOException e) {
                String error = String.format(
                        """
                        Se ha producido un error al
                        registrar la partida.
                        %s
                        """.stripIndent(), e.getLocalizedMessage());
                JOptionPane.showMessageDialog(panel, error, "Error al registrar partida", JOptionPane.ERROR_MESSAGE);
            }

            dialogo.dispose();
        }
    }

    @Override
    public void luchar() {
        ControladorCombate controlador = new ControladorCombate(gestorJuego);
        controlador.iniciar(dialogo);
        actualizarDatos();
        comprobarFinDelJuego();
    }

    @Override
    public void curarse() {
        gestorJuego.intentarCurarSuperviviente();
        actualizarDatos();
    }

    @Override
    public void buscar() {
        ResultadoBusqueda resultado = gestorJuego.buscarHabitacion();

        IntFunction<String> mensajeRuido = (numZombies) -> {
            StringBuilder mensaje = new StringBuilder("¡Has hecho ruido! ");

            if (numZombies == 0) {
                mensaje.append("Parece que no te ha escuchado nadie... Por ahora.");
                return mensaje.toString();
            }

            String[] mensajesAparicion = {
                    "acercándose a darte un abrazo",
                    "aparecer de la nada",
                    "salir de una caja",
                    "incorporándose",
                    "emerger de entre las sombras",
                    "caer del techo",
                    "entrando a la habitación",
            };

            mensaje.append(String.format("Ves a %d %s%n", numZombies, numZombies == 1 ? "zombie" : "zombies"));
            mensaje.append(mensajesAparicion[Dado.tirarDado(mensajesAparicion.length - 1)]).append(".");
            return mensaje.toString();
        };

        Function<String, String> mensajeObjeto = (mensaje) -> {
            String[] ubicaciones = {
                    "en el suelo",
                    "dentro de una caja",
                    "al rebuscar en la habitación",
                    "entre los restos de un zombie",
            };

            return mensaje + "\n" + ubicaciones[Dado.tirarDado(ubicaciones.length - 1)] + ".";
        };

        String mensaje = switch (resultado) {
            case RUIDO_SIN_CONSECUENCIAS -> mensajeRuido.apply(0);
            case RUIDO_UN_ZOMBIE -> mensajeRuido.apply(1);
            case RUIDO_DOS_ZOMBIES -> mensajeRuido.apply(2);
            case BOTIQUIN_CONSEGUIDO -> mensajeObjeto.apply("Encuentras un botiquín");
            case BOTIQUIN_NO_CONSEGUIDO -> "Encuentras un botiquín pero no puedes cargar con más";
            case PROTECCION_CONSEGUIDA -> mensajeObjeto.apply("Encuentras una protección");
            case ARMA_CONSEGUIDA -> mensajeObjeto.apply("Encuentras un arma");
            case SIN_INTENTOS -> "Estás cansado, no tienes fuerzas para buscar más en la habitación";
        };

        JOptionPane.showMessageDialog(panel, mensaje, "Mansion Zombie - Resultado búsqueda", JOptionPane.INFORMATION_MESSAGE);

        actualizarDatos();
    }

    @Override
    public void avanzar() {
        gestorJuego.avanzarSiguienteHabitacion();
        comprobarFinDelJuego();
        actualizarDatos();
    }

    @Override
    public void guardar() {
        try {
            gestorJuego.guardarJuego();
            String mensaje = """
                    Se ha guardado la
                    partida correctamente
                    """.stripIndent();
            JOptionPane.showMessageDialog(dialogo, mensaje, "Mansión Zombie", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            String mensaje = """
                    No se ha podido
                    guardar la partida
                    """.stripIndent();
            JOptionPane.showMessageDialog(dialogo, mensaje, "Mansión Zombie - Error", JOptionPane.ERROR_MESSAGE);
            System.err.println(e.getMessage());
        }
    }
}
