package es.iesluisbraille.desarrollointerfaces.modelo.guardado;

import es.iesluisbraille.desarrollointerfaces.modelo.entidad.Superviviente;

import java.io.Serializable;

public record DatosSuperviviente(
        int vida,
        int ataque,
        boolean tieneBotiquin,
        int armas,
        int protecciones) implements Serializable {
    public static DatosSuperviviente desde(Superviviente superviviente) {
        return new DatosSuperviviente(
                superviviente.getVida(),
                superviviente.getFuerza(),
                superviviente.getTieneBotiquin(),
                superviviente.getCantidadArmas(),
                superviviente.getCantidadProtecciones()
        );
    }

    public static Superviviente aEntidad(DatosSuperviviente datosSuperviviente) {
        return new Superviviente(
                datosSuperviviente.vida,
                datosSuperviviente.ataque,
                datosSuperviviente.tieneBotiquin,
                datosSuperviviente.armas,
                datosSuperviviente.protecciones
        );
    }
}
