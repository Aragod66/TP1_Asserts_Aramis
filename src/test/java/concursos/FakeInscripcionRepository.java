package concursos;

import concursos.service.InscripcionRepository;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class FakeInscripcionRepository implements InscripcionRepository {

    private Set<String> inscripciones = new HashSet<>();

    public boolean seGuardo = false;

    @Override
    public void inscribir(int idConcurso, int idParticipante, LocalDate fecha) {
        inscripciones.add(idConcurso + "-" + idParticipante);
        seGuardo = true;
    }

    @Override
    public boolean existeInscripcion(int idConcurso, int idParticipante) {
        return inscripciones.contains(idConcurso + "-" + idParticipante);
    }
}