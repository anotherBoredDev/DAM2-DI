package es.iesluisbraille.desarrollointerfaces.logica;

import es.iesluisbraille.desarrollointerfaces.excepciones.PartidaNoEncontradaException;
import es.iesluisbraille.desarrollointerfaces.modelo.Dificultad;
import es.iesluisbraille.desarrollointerfaces.modelo.EstadoJuego;
import es.iesluisbraille.desarrollointerfaces.modelo.entidad.Superviviente;
import es.iesluisbraille.desarrollointerfaces.modelo.entidad.Zombie;
import es.iesluisbraille.desarrollointerfaces.modelo.guardado.DatosHabitacion;
import es.iesluisbraille.desarrollointerfaces.modelo.guardado.DatosPartida;
import es.iesluisbraille.desarrollointerfaces.modelo.guardado.DatosSuperviviente;
import es.iesluisbraille.desarrollointerfaces.modelo.mundo.Habitacion;
import es.iesluisbraille.desarrollointerfaces.modelo.resultado.RegistroPartida;
import es.iesluisbraille.desarrollointerfaces.modelo.resultado.ReporteAtaque;
import es.iesluisbraille.desarrollointerfaces.modelo.resultado.ResultadoBusqueda;
import es.iesluisbraille.desarrollointerfaces.modelo.resultado.ResultadoPartida;
import es.iesluisbraille.desarrollointerfaces.persistencia.AlmacenamientoHistorico;
import es.iesluisbraille.desarrollointerfaces.persistencia.AlmacenamientoPartida;
import es.iesluisbraille.desarrollointerfaces.util.Dado;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class GestorJuego {
    private final AlmacenamientoPartida almacenamientoPartida;
    private final AlmacenamientoHistorico almacenamientoHistorico;

    private EstadoJuego estado;
    private Dificultad dificultad;
    private Superviviente superviviente;
    private Habitacion[] habitaciones;
    private int habitacionActualIndex;

    public GestorJuego(AlmacenamientoPartida almacenamientoPartida, AlmacenamientoHistorico almacenamientoHistorico) {
        this.almacenamientoPartida = almacenamientoPartida;
        this.almacenamientoHistorico = almacenamientoHistorico;
        this.habitaciones = new Habitacion[0];
    }

    public void iniciarJuego(Dificultad dificultad) {
        this.dificultad = dificultad;
        superviviente = new Superviviente();

        crearHabitacionesPorDificultad();
        for (int i = 0; i < habitaciones.length; i++) {
            habitaciones[i] = new Habitacion(i + 1);
        }
        habitacionActualIndex = 0;

        actualizarEstado();
    }

    public void cargarJuego() throws PartidaNoEncontradaException, IOException, ClassNotFoundException {
        DatosPartida datosPartida = almacenamientoPartida.cargar();

        dificultad = datosPartida.dificultad();
        superviviente = DatosSuperviviente.aEntidad(datosPartida.superviviente());

        crearHabitacionesPorDificultad();
        for (int i = 0; i < habitaciones.length; i++) {
            habitaciones[i] = DatosHabitacion.aEntidad(datosPartida.habitaciones().get(i));
        }
        habitacionActualIndex = datosPartida.habitacionActual();

        actualizarEstado();
    }

    public void guardarJuego() throws IOException {
        DatosPartida datos = new DatosPartida(
                dificultad,
                DatosSuperviviente.desde(superviviente),
                Arrays.stream(habitaciones)
                        .map(DatosHabitacion::desde)
                        .toList(),
                habitacionActualIndex
        );
        almacenamientoPartida.guardar(datos);
    }

    public void finalizarPartida(ResultadoPartida resultado) throws IOException {
        RegistroPartida r = new RegistroPartida(
                resultado,
                dificultad,
                getNumeroHabitacionActual(),
                superviviente.getVida(),
                superviviente.getTieneBotiquin(),
                superviviente.getCantidadArmas(),
                superviviente.getCantidadProtecciones()
        );

        almacenamientoHistorico.guardarRegistro(r);
    }

    private void crearHabitacionesPorDificultad() {
        int numeroHabitaciones = switch (dificultad) {
            case FACIL -> 5;
            case NORMAL -> 7;
            case DIFICIL -> 10;
        };
        habitaciones = new Habitacion[numeroHabitaciones];
    }

    private void actualizarEstado() {
        if (superviviente.getVida() <= 0) {
            estado = EstadoJuego.DERROTA;
        } else if (habitacionActualIndex >= habitaciones.length) {
            estado = EstadoJuego.VICTORIA;
        } else if (!getZombiesEnHabitacionActual().isEmpty()) {
            estado = EstadoJuego.COMBATE;
        } else {
            estado = EstadoJuego.EXPLORACION;
        }
    }

    public ReporteAtaque ejecutarTurnoAtaque() {
        Zombie enemigo = getZombiesEnHabitacionActual().getFirst();
        int danioSuperviviente, danioEnemigo;

        danioSuperviviente = superviviente.atacar(enemigo);

        if (enemigo.getVida() <= 0) {
            getZombiesEnHabitacionActual().remove(enemigo);
            actualizarEstado();
            return new ReporteAtaque(danioSuperviviente, 0, true);
        }

        danioEnemigo = enemigo.atacar(superviviente);

        actualizarEstado();
        return new ReporteAtaque(danioSuperviviente, danioEnemigo, false);
    }

    public boolean intentarCurarSuperviviente() {
        return superviviente.usarBotiquin();
    }

    public ResultadoBusqueda buscarHabitacion() {
        if (getIntentosBusquedaEnHabitacionActual() <= 0) {
            return ResultadoBusqueda.SIN_INTENTOS;
        }

        ResultadoBusqueda resultado;

        int dado = Dado.tirarDado(100);

        if (dado <= 75) {
            dado = Dado.tirarDado(100);

            resultado = ResultadoBusqueda.RUIDO_SIN_CONSECUENCIAS;

            if (dado > 40 && dado <= 80) {
                getHabitacionActual().generarZombies(1);
                resultado = ResultadoBusqueda.RUIDO_UN_ZOMBIE;
            } else if (dado > 80 && dado <= 100) {
                getHabitacionActual().generarZombies(2);
                resultado = ResultadoBusqueda.RUIDO_DOS_ZOMBIES;
            }
        } else if (dado <= 90) {
            resultado = superviviente.intentarConseguirBotiquin() ? ResultadoBusqueda.BOTIQUIN_CONSEGUIDO : ResultadoBusqueda.BOTIQUIN_NO_CONSEGUIDO;
        } else if (dado <= 95) {
            superviviente.conseguirProteccion();
            resultado = ResultadoBusqueda.PROTECCION_CONSEGUIDA;
        } else {
            superviviente.conseguirArma();
            resultado = ResultadoBusqueda.ARMA_CONSEGUIDA;
        }

        getHabitacionActual().consumirBusqueda();
        actualizarEstado();
        return resultado;
    }

    public void avanzarSiguienteHabitacion() {
        habitacionActualIndex++;
        actualizarEstado();
    }

    public EstadoJuego getEstado() {
        return estado;
    }

    public Superviviente getSuperviviente() {
        return superviviente;
    }

    public int getCantidadHabitaciones() {
        return habitaciones.length;
    }

    private Habitacion getHabitacionActual() {
        return habitaciones[Math.min(habitacionActualIndex, habitaciones.length - 1)];
    }

    public int getNumeroHabitacionActual() {
        return getHabitacionActual().getNumero();
    }

    public int getIntentosBusquedaEnHabitacionActual() {
        return getHabitacionActual().getIntentosBusqueda();
    }

    public List<Zombie> getZombiesEnHabitacionActual() {
        return getHabitacionActual().getZombies();
    }

    public int getCantidadZombiesEnHabitacionActual() {
        return getZombiesEnHabitacionActual().size();
    }

}
