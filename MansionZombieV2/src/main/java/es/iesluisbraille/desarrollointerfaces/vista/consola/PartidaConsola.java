package es.iesluisbraille.desarrollointerfaces.vista.consola;

import es.iesluisbraille.desarrollointerfaces.logica.GestorJuego;
import es.iesluisbraille.desarrollointerfaces.modelo.Dificultad;
import es.iesluisbraille.desarrollointerfaces.modelo.EstadoJuego;
import es.iesluisbraille.desarrollointerfaces.modelo.entidades.Zombie;
import es.iesluisbraille.desarrollointerfaces.modelo.resultados.ReporteAtaque;
import es.iesluisbraille.desarrollointerfaces.modelo.resultados.ResultadoBusqueda;

public class PartidaConsola {
    private final GestorJuego gestorJuego;
    private final LectorConsola lectorConsola;

    public PartidaConsola(GestorJuego gestorJuego, LectorConsola lectorConsola) {
        this.gestorJuego = gestorJuego;
        this.lectorConsola = lectorConsola;
    }

    public void iniciar() {
        mostrarMenuPrincipal();
        int dificultadUsuario = lectorConsola.leerEnteroEnRango("Opción", 1, 2);

        Dificultad dificultad = switch (dificultadUsuario) {
            case 1 -> Dificultad.FACIL;
            case 2 -> Dificultad.DIFICIL;
            default -> throw new IllegalArgumentException("No existe esa dificultad: " + dificultadUsuario);
        };

        gestorJuego.iniciarJuego(dificultad);

        while (gestorJuego.getEstado() != EstadoJuego.VICTORIA && gestorJuego.getEstado() != EstadoJuego.DERROTA) {
            mostrarMenuAcciones();
            int accion = lectorConsola.leerEntero("Acción");
            procesarAccion(accion);
        }

        mostrarMenuFinal();
    }

    private void imprimirSeparador() {
        System.out.println("----------------------------------------");
    }

    private void mostrarMenuPrincipal() {
        imprimirSeparador();
        System.out.println("BIENVENIDO A LA MANSIÓN ZOMBIE");
        System.out.println("Elige dificultad:");
        System.out.println("1. Fácil (5 Habitaciones)");
        System.out.println("2. Difícil (10 Habitaciones)");
        imprimirSeparador();
    }

    private void mostrarMenuFinal() {
        imprimirSeparador();
        if (gestorJuego.getEstado() == EstadoJuego.VICTORIA) {
            System.out.println("¡¡¡HAS ESCAPADO DE LA MANSIÓN ZOMBIE HAS VICTORIA!!!");
        } else if (gestorJuego.getEstado() == EstadoJuego.DERROTA) {
            System.out.println("TUS PUNTOS DE VIDA HAN LLEGADO A 0");
            System.out.println("¡HAS PERDIDO!");
        }
    }

    private void mostrarMenuAcciones() {
        int vidaSuperviviente = gestorJuego.getSuperviviente().getVida();
        int proteccionesSuperviviente = gestorJuego.getSuperviviente().getCantidadProtecciones();
        int armasSuperviviente = gestorJuego.getSuperviviente().getCantidadArmas();

        int cantidadZombies = gestorJuego.getCantidadZombiesEnHabitacionActual();

        int intentosBusquedaRestantes = gestorJuego.getIntentosBusquedaEnHabitacionActual();

        imprimirSeparador();
        System.out.println("PV: " + vidaSuperviviente + " | PROTECCIÓN: " + proteccionesSuperviviente + " | ARMAS: " + armasSuperviviente);
        System.out.println("HABITACIÓN " + (gestorJuego.getHabitacionActualIndex() + 1) + " | ZOMBIES: " + cantidadZombies);
        System.out.println("¿QUÉ ACCIÓN QUIERES REALIZAR?");

        if (gestorJuego.getEstado() == EstadoJuego.COMBATE) {
            System.out.println("1. COMBATIR ZOMBIES");
        } else if (gestorJuego.getEstado() == EstadoJuego.EXPLORACION) {
            System.out.println("2. CURARSE");
            System.out.println("3. BUSCAR LA HABITACIÓN (" + intentosBusquedaRestantes + " INTENTO" + (intentosBusquedaRestantes != 1 ? "S" : "") + ")");
            System.out.println("4. AVANZAR DE HABITACIÓN");
        }
        imprimirSeparador();
    }


    private void mostrarEstadoCombate(int ronda) {
        Zombie enemigoActual = gestorJuego.getZombiesEnHabitacionActual().getFirst();
        String nombreEnemigo = enemigoActual.getNombre();
        int vidaEnemigo = enemigoActual.getVida();

        int vidaSuperviviente = gestorJuego.getSuperviviente().getVida();
        int proteccionesSuperviviente = gestorJuego.getSuperviviente().getCantidadProtecciones();
        int armasSuperviviente = gestorJuego.getSuperviviente().getCantidadArmas();

        imprimirSeparador();
        System.out.println("RONDA " + ronda);
        System.out.println("---");
        System.out.println("PV: " + vidaSuperviviente + " | PROTECCIÓN: " + proteccionesSuperviviente + " | ARMAS: " + armasSuperviviente);
        System.out.println(nombreEnemigo + " | PV: " + vidaEnemigo);
        System.out.println("---");
    }

    private void mostrarResultadoCombate(ReporteAtaque resultado) {
        System.out.println("El superviviente ataca con " + resultado.danioSuperviviente() + (resultado.danioSuperviviente() != 0 ? " puntos" : " punto") + " de ataque.");
        if (resultado.danioEnemigo() != 0 || !resultado.enemigoDerrotado()) {
            System.out.println("El enemigo ataca con " + resultado.danioEnemigo() + (resultado.danioEnemigo() != 0 ? " puntos" : " punto") + " de ataque.");
        } else {
            System.out.println("Has eliminado al enemigo.");
        }
    }

    private void mostrarResultadoCuracion(boolean exito) {
        if (exito) {
            System.out.println("Te has curado exitosamente. Ya no tienes botiquines.");
        } else {
            System.out.println("No tienes botiquines.");
        }
    }

    private void mostrarResultadoBusqueda(ResultadoBusqueda resultado) {
        switch (resultado) {
            case RUIDO_SIN_CONSECUENCIAS -> System.out.println("¡Has hecho ruido! Por suerte nadie te ha escuchado.");
            case RUIDO_UN_ZOMBIE ->
                    System.out.println("¡Has hecho ruido! Te ha escuchado un zombie y ha entrado a la habitación.");
            case RUIDO_DOS_ZOMBIES ->
                    System.out.println("¡Has hecho mucho ruido! Te han escuchado dos zombies y han entrado a la habitación.");
            case BOTIQUIN_CONSEGUIDO -> System.out.println("Has encontrado 1 botiquín.");
            case BOTIQUIN_NO_CONSEGUIDO ->
                    System.out.println("Has encontrado un botiquín pero no puedes cargar con más.");
            case PROTECCION_CONSEGUIDA -> System.out.println("Has conseguido una protección.");
            case ARMA_CONSEGUIDA -> System.out.println("Has conseguido un arma.");
            case SIN_INTENTOS -> System.out.println("No te quedan intentos de búsqueda.");
        }
    }

    private void procesarAccion(int accion) {
        EstadoJuego estado = gestorJuego.getEstado();

        switch (accion) {
            // REALIZAR TURNO DE COMBATE
            case 1 -> {
                if (estado == EstadoJuego.COMBATE) {
                    int ronda = 1;
                    do {
                        mostrarEstadoCombate(ronda++);
                        ReporteAtaque resultado = gestorJuego.ejecutarTurnoAtaque();
                        mostrarResultadoCombate(resultado);
                        estado = gestorJuego.getEstado();
                    } while (estado == EstadoJuego.COMBATE);
                } else {
                    System.out.println("Acción prohibida: No hay zombies que atacar.");
                }
            }

            // CURARSE
            case 2 -> {
                if (estado == EstadoJuego.EXPLORACION) {
                    mostrarResultadoCuracion(gestorJuego.intentarCurarSuperviviente());
                } else {
                    System.out.println("Acción prohibida: Estás en combate.");
                }
            }

            // BUSCAR EN LA HABITACIÓN
            case 3 -> {
                if (estado == EstadoJuego.EXPLORACION) {
                    mostrarResultadoBusqueda(gestorJuego.buscarHabitacion());
                } else {
                    System.out.println("Acción prohibida: Estás en combate.");
                }
            }

            // AVANZAR DE HABITACIÓN
            case 4 -> {
                if (estado == EstadoJuego.EXPLORACION) {
                    gestorJuego.avanzarSiguienteHabitacion();
                } else {
                    System.out.println("Acción prohibida: Quedan zombies en la habitación.");
                }
            }

            default -> System.out.println("Acción no encontrada.");
        }
    }
}