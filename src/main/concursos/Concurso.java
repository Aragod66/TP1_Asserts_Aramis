package concursos;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.io.FileWriter;

public class Concurso {

    private final LocalDate fechaApertura;
    private final LocalDate fechaClausura;
    private final ArrayList<Participante> participantes = new ArrayList<>();
    public static final String FUERA_DE_FECHA = "Inscripción fuera de fecha";
    public static final String YA_INSCRIPTO = "El participante ya está inscripto";
    public static final String FIN_ANTES_DE_INICIO = "La fecha de clausura no puede ser anterior a la de apertura";

    private static int contadorConcurso = 0;
    private int idConcurso;

    public Concurso(LocalDate fechaApertura, LocalDate fechaClausura) {
        if (fechaClausura.isBefore(fechaApertura)) {
            throw new IllegalArgumentException(FIN_ANTES_DE_INICIO);
        }
        this.idConcurso = contadorConcurso;
        contadorConcurso ++;
        this.fechaApertura = fechaApertura;
        this.fechaClausura = fechaClausura;
    }

    private boolean estaDentroDeRango(LocalDate fecha) {
        return (fecha.isEqual(fechaApertura) || fecha.isAfter(fechaApertura)) &&
                (fecha.isEqual(fechaClausura) || fecha.isBefore(fechaClausura));
    }

    public boolean isInscripto(Participante participante){
        return participantes.contains(participante);
    }

    public void inscribir(Participante participante) {

        LocalDate hoy = LocalDate.now();

        //esta dentro del rango?
        boolean dentroDeRango = estaDentroDeRango(hoy);

        //si no esta en el rango
        if (!dentroDeRango) {
            throw new IllegalStateException(FUERA_DE_FECHA);
        }
        //si esta en el rango, pero el participante ya estaba
        if (isInscripto(participante)) {
            throw new IllegalStateException(YA_INSCRIPTO);
        }
        //si esta en el rango y no estaba ya inscripto
        participantes.add(participante);

        //agregarlo al txt

        //escribirTxt(LocalDate.now(), participante.getIdParticipante());

        //si es el dia de la apertura, puntos extra
        if (hoy.isEqual(fechaApertura)) {
            participante.sumarPuntos(10);
        }

    }

    private void escribirTxt(LocalDate fechaInscripcion, int idParticipante){
        try {
            FileWriter writer = new FileWriter("src/main/concursos/datos/ConcursoParticipante.txt", true);
            writer.write(fechaInscripcion + "," + this.idConcurso + "," + idParticipante + "\n");
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}