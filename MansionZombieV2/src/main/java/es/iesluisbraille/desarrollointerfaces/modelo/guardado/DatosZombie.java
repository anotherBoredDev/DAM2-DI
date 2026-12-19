package es.iesluisbraille.desarrollointerfaces.modelo.guardado;

import es.iesluisbraille.desarrollointerfaces.modelo.entidad.Zombie;

import java.io.Serializable;

public record DatosZombie(String nombre, int vida, int ataque) implements Serializable {
    public static DatosZombie desde(Zombie zombie) {
        return new DatosZombie(zombie.getNombre(), zombie.getVida(), zombie.getFuerza());
    }

    public static Zombie aEntidad(DatosZombie datosZombie) {
        return new Zombie(datosZombie.nombre, datosZombie.vida, datosZombie.ataque);
    }
}
