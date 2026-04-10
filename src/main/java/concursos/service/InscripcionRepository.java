package concursos.service;

import java.time.LocalDate;

public interface InscripcionRepository {
    void inscribir(int idConcurso, int idParticipante, LocalDate fecha);
    boolean existeInscripcion(int idConcurso, int idParticipante);
}