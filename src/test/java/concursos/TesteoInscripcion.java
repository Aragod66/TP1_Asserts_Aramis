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
        concurso.setIdConcurso(1);

        Participante p = new Participante("Juan", "test@mail.com");
        p.setIdParticipante(1);

        FakeInscripcionRepository repo = new FakeInscripcionRepository();
        FakeEmailSender email = new FakeEmailSender();

        concurso.inscribir(p, repo, email);

        assertTrue(repo.existeInscripcion(1, 1));
    }

    @Test
    public void inscripcionPrimerDiaDa10Puntos() {

        Concurso concurso = new Concurso(LocalDate.now(), LocalDate.now().plusDays(5));
        concurso.setIdConcurso(1);

        Participante p = new Participante("Pedro", "test@mail.com");
        p.setIdParticipante(1);

        FakeInscripcionRepository repo = new FakeInscripcionRepository();
        FakeEmailSender email = new FakeEmailSender();

        concurso.inscribir(p, repo, email);

        assertEquals(10, p.consultarPuntos());
    }

    @Test
    public void inscripcionPrimerDia() {

        Concurso concurso = new Concurso(LocalDate.now(), LocalDate.now().plusDays(5));
        concurso.setIdConcurso(1);

        Participante p = new Participante("Julian", "test@mail.com");
        p.setIdParticipante(1);

        FakeInscripcionRepository repo = new FakeInscripcionRepository();
        FakeEmailSender email = new FakeEmailSender();

        concurso.inscribir(p, repo, email);

        assertTrue(repo.existeInscripcion(1, 1));
    }

    @Test
    public void antesDeApertura() {

        Concurso concurso = new Concurso(LocalDate.now().plusDays(1), LocalDate.now().plusDays(5));
        concurso.setIdConcurso(1);

        Participante p = new Participante("Alberto", "test@mail.com");
        p.setIdParticipante(1);

        FakeInscripcionRepository repo = new FakeInscripcionRepository();
        FakeEmailSender email = new FakeEmailSender();

        Exception ex = assertThrows(IllegalStateException.class,
                () -> concurso.inscribir(p, repo, email));

        assertEquals(Concurso.FUERA_DE_FECHA, ex.getMessage());
    }

    @Test
    public void despuesDeApertura() {

        Concurso concurso = new Concurso(LocalDate.now().minusDays(5), LocalDate.now().minusDays(1));
        concurso.setIdConcurso(1);

        Participante p = new Participante("Maria", "test@mail.com");
        p.setIdParticipante(1);

        FakeInscripcionRepository repo = new FakeInscripcionRepository();
        FakeEmailSender email = new FakeEmailSender();

        Exception ex = assertThrows(IllegalStateException.class,
                () -> concurso.inscribir(p, repo, email));

        assertEquals(Concurso.FUERA_DE_FECHA, ex.getMessage());
    }

    @Test
    public void participanteYaInscripto() {

        Concurso concurso = new Concurso(LocalDate.now(), LocalDate.now().plusDays(5));
        concurso.setIdConcurso(1);

        Participante p = new Participante("Rosa", "test@mail.com");
        p.setIdParticipante(1);

        FakeInscripcionRepository repo = new FakeInscripcionRepository();
        FakeEmailSender email = new FakeEmailSender();

        concurso.inscribir(p, repo, email);

        Exception ex = assertThrows(IllegalStateException.class,
                () -> concurso.inscribir(p, repo, email));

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
        concurso.setIdConcurso(1);

        Participante p1 = new Participante("Juan", "a@mail.com");
        Participante p2 = new Participante("Juana", "b@mail.com");
        Participante p3 = new Participante("Juan Emilio", "c@mail.com");

        p1.setIdParticipante(1);
        p2.setIdParticipante(2);
        p3.setIdParticipante(3);

        FakeInscripcionRepository repo = new FakeInscripcionRepository();
        FakeEmailSender email = new FakeEmailSender();

        concurso.inscribir(p1, repo, email);
        concurso.inscribir(p2, repo, email);
        concurso.inscribir(p3, repo, email);

        assertTrue(
                repo.existeInscripcion(1, 1) &&
                        repo.existeInscripcion(1, 2) &&
                        repo.existeInscripcion(1, 3)
        );
    }

    //nuevos Test

    @Test
    public void seEnviaMailAlInscribirse() {

        Concurso concurso = new Concurso(LocalDate.now(), LocalDate.now().plusDays(5));
        concurso.setIdConcurso(1);

        Participante p = new Participante("Juan", "test@mail.com");
        p.setIdParticipante(1);

        FakeInscripcionRepository repo = new FakeInscripcionRepository();
        FakeEmailSender email = new FakeEmailSender();

        concurso.inscribir(p, repo, email);

        assertTrue(email.seEnvio);
    }

    @Test
    public void noSeEnviaMailSiFallaInscripcion() {

        Concurso concurso = new Concurso(LocalDate.now().plusDays(1), LocalDate.now().plusDays(5));
        concurso.setIdConcurso(1);

        Participante p = new Participante("Juan", "test@mail.com");
        p.setIdParticipante(1);

        FakeInscripcionRepository repo = new FakeInscripcionRepository();
        FakeEmailSender email = new FakeEmailSender();

        assertThrows(IllegalStateException.class,
                () -> concurso.inscribir(p, repo, email));

        assertFalse(email.seEnvio);
    }@Test
    public void seGuardaInscripcionEnRepositorio() {

        Concurso concurso = new Concurso(LocalDate.now(), LocalDate.now().plusDays(5));
        concurso.setIdConcurso(1);

        Participante p = new Participante("Ana", "ana@mail.com");
        p.setIdParticipante(1);

        FakeInscripcionRepository repo = new FakeInscripcionRepository();
        FakeEmailSender email = new FakeEmailSender();

        concurso.inscribir(p, repo, email);

        assertTrue(repo.seGuardo);
    }@Test
    public void noSeGuardaSiYaEstaInscripto() {

        Concurso concurso = new Concurso(LocalDate.now(), LocalDate.now().plusDays(5));
        concurso.setIdConcurso(1);

        Participante p = new Participante("Ana", "ana@mail.com");
        p.setIdParticipante(1);

        FakeInscripcionRepository repo = new FakeInscripcionRepository();
        FakeEmailSender email = new FakeEmailSender();

        concurso.inscribir(p, repo, email);

        Exception ex = assertThrows(IllegalStateException.class,
                () -> concurso.inscribir(p, repo, email));

        assertEquals(Concurso.YA_INSCRIPTO, ex.getMessage());
    }

    @Test
    public void enviaMailAMultiplesParticipantes() {

        Concurso concurso = new Concurso(LocalDate.now(), LocalDate.now().plusDays(5));
        concurso.setIdConcurso(1);

        Participante p1 = new Participante("A", "a@mail.com");
        Participante p2 = new Participante("B", "b@mail.com");

        p1.setIdParticipante(1);
        p2.setIdParticipante(2);

        FakeInscripcionRepository repo = new FakeInscripcionRepository();
        FakeEmailSender email = new FakeEmailSender();

        concurso.inscribir(p1, repo, email);
        concurso.inscribir(p2, repo, email);

        assertTrue(email.seEnvio); // al menos uno fue enviado
    }

    @Test
    public void noSumaPuntosSiNoEsPrimerDia() {

        Concurso concurso = new Concurso(LocalDate.now().minusDays(2), LocalDate.now().plusDays(5));
        concurso.setIdConcurso(1);

        Participante p = new Participante("Luis", "luis@mail.com");
        p.setIdParticipante(1);

        FakeInscripcionRepository repo = new FakeInscripcionRepository();
        FakeEmailSender email = new FakeEmailSender();

        concurso.inscribir(p, repo, email);

        assertEquals(0, p.consultarPuntos());
    }
}