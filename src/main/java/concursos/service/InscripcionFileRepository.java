package concursos.service;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;

public class InscripcionFileRepository implements InscripcionRepository {

    private String path = "inscripciones.txt";

    @Override
    public void inscribir(int idConcurso, int idParticipante, LocalDate fecha) {

        try (FileWriter writer = new FileWriter(path, true)) {

            String linea = fecha + ", " + idParticipante + ", " + idConcurso + "\n";
            writer.write(linea);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean existeInscripcion(int idConcurso, int idParticipante) {
        return false;
    }
}