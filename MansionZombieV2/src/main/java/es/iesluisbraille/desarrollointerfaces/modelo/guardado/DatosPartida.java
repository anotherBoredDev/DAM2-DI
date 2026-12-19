package es.iesluisbraille.desarrollointerfaces.modelo.guardado;

import es.iesluisbraille.desarrollointerfaces.modelo.Dificultad;

import java.io.Serializable;
import java.util.List;

public record DatosPartida(
        Dificultad dificultad,
        DatosSuperviviente superviviente,
        List<DatosHabitacion> habitaciones,
        int habitacionActual
) implements Serializable {
    public DatosPartida {
        habitaciones = List.copyOf(habitaciones);
    }
}
