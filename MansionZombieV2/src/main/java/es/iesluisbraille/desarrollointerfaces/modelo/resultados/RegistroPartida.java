package es.iesluisbraille.desarrollointerfaces.modelo.resultados;

import es.iesluisbraille.desarrollointerfaces.modelo.Dificultad;

public record RegistroPartida(ResultadoPartida resultado, Dificultad dificultad, int habitacion, int vidaRestante,
                              boolean tieneBotiquin, int armas, int protecciones) {
}
