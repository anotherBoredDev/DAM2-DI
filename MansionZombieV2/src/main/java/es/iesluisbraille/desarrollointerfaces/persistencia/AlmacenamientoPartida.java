package es.iesluisbraille.desarrollointerfaces.persistencia;

import es.iesluisbraille.desarrollointerfaces.excepciones.PartidaNoEncontradaException;
import es.iesluisbraille.desarrollointerfaces.modelo.guardado.DatosPartida;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class AlmacenamientoPartida {
    private static final Path RUTA_GUARDADO = Path.of("datos", "partida.sav");

    public void guardar(DatosPartida datos) throws IOException {
        if (Files.notExists(RUTA_GUARDADO)) {
            Files.createDirectories(RUTA_GUARDADO.getParent());
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(RUTA_GUARDADO))) {
            oos.writeObject(datos);
        }
    }

    public DatosPartida cargar() throws PartidaNoEncontradaException, IOException, ClassNotFoundException {
        if (Files.notExists(RUTA_GUARDADO)) {
            throw new PartidaNoEncontradaException("No existe ningún archivo de guardado");
        }

        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(RUTA_GUARDADO))) {
            return (DatosPartida) ois.readObject();
        }
    }
}
