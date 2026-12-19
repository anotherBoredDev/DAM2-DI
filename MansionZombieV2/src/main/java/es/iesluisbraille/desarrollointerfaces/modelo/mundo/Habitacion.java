package es.iesluisbraille.desarrollointerfaces.modelo.mundo;

import es.iesluisbraille.desarrollointerfaces.modelo.entidad.Zombie;
import es.iesluisbraille.desarrollointerfaces.util.Dado;

import java.util.ArrayList;
import java.util.List;

public class Habitacion {
    private final int numero;
    private final List<Zombie> zombies;
    private int intentosBusqueda;

    public Habitacion(int numero, List<Zombie> zombies, int intentosBusqueda) {
        this.numero = numero;
        this.zombies = zombies;
        this.intentosBusqueda = intentosBusqueda;
    }

    public Habitacion(int numero) {
        this(numero, new ArrayList<>(), 3);
        generarZombie();
    }

    private void generarZombie() {
        String nombre = "Zombie " + (zombies.size() + 1);
        int vida = Dado.tirarDado(0, 1) + 2 + (numero - 1);
        int fuerza = Dado.tirarDado(0, 1) + 2 + (numero - 1);

        Zombie zombie = new Zombie(nombre, vida, fuerza);

        zombies.add(zombie);
    }

    public void generarZombies(int cantidad) {
        for (int i = 0; i < cantidad; i++) {
            generarZombie();
        }
    }

    public int getNumero() {
        return numero;
    }

    public int getIntentosBusqueda() {
        return intentosBusqueda;
    }

    public void consumirBusqueda() {
        intentosBusqueda -= 1;
    }

    public List<Zombie> getZombies() {
        return zombies;
    }
}
