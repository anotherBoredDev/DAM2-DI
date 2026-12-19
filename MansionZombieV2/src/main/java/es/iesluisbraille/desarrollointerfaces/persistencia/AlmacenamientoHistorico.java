package es.iesluisbraille.desarrollointerfaces.persistencia;

import es.iesluisbraille.desarrollointerfaces.modelo.Dificultad;
import es.iesluisbraille.desarrollointerfaces.modelo.resultado.RegistroPartida;
import es.iesluisbraille.desarrollointerfaces.modelo.resultado.ResultadoPartida;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class AlmacenamientoHistorico {
    private static final Path RUTA_HISTORICO = Path.of("datos", "historial.txt");

    public void guardarRegistro(RegistroPartida registro) throws IOException {
        if (Files.notExists(RUTA_HISTORICO)) {
            Files.createDirectories(RUTA_HISTORICO.getParent());
        }

        String linea = registro.resultado().name() + ";"
                + registro.dificultad().name() + ";"
                + registro.vidaRestante() + ";"
                + registro.habitacion() + ";"
                + registro.tieneBotiquin() + ";"
                + registro.armas() + ";"
                + registro.protecciones()
                + System.lineSeparator();

        Files.writeString(
                RUTA_HISTORICO,
                linea,
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
        );
    }

    public List<RegistroPartida> cargarRegistros() throws IOException {
        if (Files.notExists(RUTA_HISTORICO)) {
            return new ArrayList<>();
        }

        List<RegistroPartida> registros = new ArrayList<>();
        List<String> lineas = Files.readAllLines(RUTA_HISTORICO);
        for (String linea : lineas) {
            if (linea.isBlank()) {
                continue;
            }

            String[] datos = linea.split(";");
            if (datos.length < 7) {
                System.err.println("Registro incompleto en " + RUTA_HISTORICO + ":" + linea);
                continue;
            }

            try {
                RegistroPartida r = new RegistroPartida(
                        ResultadoPartida.valueOf(datos[0]),
                        Dificultad.valueOf(datos[1]),
                        Integer.parseInt(datos[2]),
                        Integer.parseInt(datos[3]),
                        Boolean.parseBoolean(datos[4]),
                        Integer.parseInt(datos[5]),
                        Integer.parseInt(datos[6])
                );
                registros.add(r);
            } catch (IllegalArgumentException e) {
                System.err.println("Argumento ilegal en " + RUTA_HISTORICO + " al leer el registro " + linea
                        + System.lineSeparator() + e.getLocalizedMessage());
            }
        }

        return registros;
    }
}
