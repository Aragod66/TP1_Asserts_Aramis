package concursos;

import concursos.modelo.Concurso;
import concursos.modelo.Participante;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class TesteoInscripcion {

    @Test
    public void inscripcionNormal() {
        Concurso concurso = new Concurso(LocalDate.now().minusDays(1), LocalDate.now().plusDays(5));
        concurso.guardar();

        Participante p = new Participante("Juan");
        p.guardar();

        p.inscribirse(concurso);

        assertTrue(concurso.isInscripto(p));
    }

    @Test
    public void inscripcionPrimerDiaDa10Puntos() {
        Concurso concurso = new Concurso(LocalDate.now(), LocalDate.now().plusDays(5));
        concurso.guardar();

        Participante p = new Participante("Pedro");
        p.guardar();

        p.inscribirse(concurso);

        assertEquals(10, p.consultarPuntos());
    }

    @Test
    public void inscripcionPrimerDia() {
        Concurso concurso = new Concurso(LocalDate.now(), LocalDate.now().plusDays(5));
        concurso.guardar();

        Participante p = new Participante("Julian");
        p.guardar();

        p.inscribirse(concurso);

        assertTrue(concurso.isInscripto(p));
    }

    @Test
    public void antesDeApertura() {
        Concurso concurso = new Concurso(LocalDate.now().plusDays(1), LocalDate.now().plusDays(5));
        concurso.guardar();

        Participante p = new Participante("Alberto");
        p.guardar();

        Exception ex = assertThrows(IllegalStateException.class, () -> p.inscribirse(concurso));

        assertEquals(Concurso.FUERA_DE_FECHA, ex.getMessage());
    }

    @Test
    public void despuesDeApertura() {
        Concurso concurso = new Concurso(LocalDate.now().minusDays(5), LocalDate.now().minusDays(1));
        concurso.guardar();

        Participante p = new Participante("Maria");
        p.guardar();

        Exception ex = assertThrows(IllegalStateException.class, () -> p.inscribirse(concurso));

        assertEquals(Concurso.FUERA_DE_FECHA, ex.getMessage());
    }

    @Test
    public void participanteYaInscripto() {
        Concurso concurso = new Concurso(LocalDate.now(), LocalDate.now().plusDays(5));
        concurso.guardar();

        Participante p = new Participante("Rosa");
        p.guardar();

        p.inscribirse(concurso);

        Exception ex = assertThrows(IllegalStateException.class, () -> p.inscribirse(concurso));

        assertEquals(Concurso.YA_INSCRIPTO, ex.getMessage());
    }

    @Test
    public void inicioAntesFIN() {
        Exception ex = assertThrows(IllegalArgumentException.class,
                () -> new Concurso(LocalDate.now(), LocalDate.now().minusDays(1)));

        assertEquals(Concurso.FIN_ANTES_DE_INICIO, ex.getMessage());
    }

    @Test
    public void inscripcionesMultiples() {
        Concurso concurso = new Concurso(LocalDate.now().minusDays(1), LocalDate.now().plusDays(5));
        concurso.guardar();

        Participante p = new Participante("Juan");
        Participante p2 = new Participante("Juana");
        Participante p3 = new Participante("Juan Emilio");

        p.guardar();
        p2.guardar();
        p3.guardar();

        p.inscribirse(concurso);
        p2.inscribirse(concurso);
        p3.inscribirse(concurso);

        assertTrue(concurso.isInscripto(p) && concurso.isInscripto(p2) && concurso.isInscripto(p3));
    }
}