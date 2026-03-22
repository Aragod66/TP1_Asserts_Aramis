package concursos;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

public class TesteoInscripcion {

    //se inscribe un dia que no sea el de apertura
    @Test
    public void inscripcionNormal() {
        Concurso concurso = new Concurso(LocalDate.now().minusDays(1), LocalDate.now().plusDays(5));

        Participante p = new Participante();

        p.inscribirse(concurso);

        assertTrue(concurso.isInscripto(p));
    }

    //se inscribe el mismo dia de apertura
    @Test
    public void inscripcionPrimerDiaDa10Puntos() {
        Concurso concurso = new Concurso(LocalDate.now(), LocalDate.now().plusDays(5));

        Participante p = new Participante();

        p.inscribirse(concurso);

        assertEquals(10, p.consultarPuntos());
    }

    @Test
    public void inscripcionPrimerDia() {
        Concurso concurso = new Concurso(LocalDate.now(), LocalDate.now().plusDays(5));

        Participante p = new Participante();

        p.inscribirse(concurso);

        assertTrue(concurso.isInscripto(p));
    }

    //se inscribe fuera del rango
    @Test
    public void antesDeApertura(){
        Concurso concurso = new Concurso(LocalDate.now().plusDays(1), LocalDate.now().plusDays(5));
        Participante p = new Participante();

        Exception ex = assertThrows(IllegalStateException.class, () -> p.inscribirse(concurso));

        assertEquals(Concurso.FUERA_DE_FECHA, ex.getMessage());
    }

    @Test
    public void despuesDeApertura(){
        Concurso concurso = new Concurso(LocalDate.now().minusDays(5), LocalDate.now().minusDays(1));
        Participante p = new Participante();

        Exception ex = assertThrows(IllegalStateException.class, () -> p.inscribirse(concurso));

        assertEquals(Concurso.FUERA_DE_FECHA, ex.getMessage());
    }

    //participante ya se habia inscripto
    @Test
    public void participanteYaInscripto() {
        Concurso concurso = new Concurso(LocalDate.now(), LocalDate.now().plusDays(5));

        Participante p = new Participante();

        p.inscribirse(concurso);

        Exception ex = assertThrows(IllegalStateException.class, () -> p.inscribirse(concurso));

        assertEquals(Concurso.YA_INSCRIPTO, ex.getMessage());
    }

    //fecha de fin antes de inicio
    @Test
    public void inicioAntesFIN(){
        Exception ex = assertThrows(IllegalArgumentException.class, () -> new Concurso(LocalDate.now(), LocalDate.now().minusDays(1)));

        assertEquals(Concurso.FIN_ANTES_DE_INICIO, ex.getMessage());

    }


}