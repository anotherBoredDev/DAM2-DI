package es.iesluisbraille.desarrollointerfaces.modelo.guardado;

import es.iesluisbraille.desarrollointerfaces.modelo.entidad.Zombie;
import es.iesluisbraille.desarrollointerfaces.modelo.mundo.Habitacion;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public record DatosHabitacion(int numero, List<DatosZombie> zombies, int intentosBusqueda) implements Serializable {
    public DatosHabitacion {
        zombies = List.copyOf(zombies);
    }

    public static DatosHabitacion desde(Habitacion habitacion) {
        List<DatosZombie> datosZombies = habitacion.getZombies().stream().map(DatosZombie::desde).toList();
        return new DatosHabitacion(habitacion.getNumero(), datosZombies, habitacion.getIntentosBusqueda());
    }

    public static Habitacion aEntidad(DatosHabitacion datosHabitacion) {
        List<Zombie> zombies = datosHabitacion.zombies.stream().map(DatosZombie::aEntidad).collect(Collectors.toCollection(ArrayList::new));
        return new Habitacion(datosHabitacion.numero, zombies, datosHabitacion.intentosBusqueda);
    }
}
