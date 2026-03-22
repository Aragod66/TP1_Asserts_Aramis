package concursos;
import java.time.LocalDate;
import java.util.ArrayList;

public class Concurso {

    private final LocalDate fechaApertura;
    private final LocalDate fechaClausura;
    private final ArrayList<Participante> participantes = new ArrayList<>();
    public static final String FUERA_DE_FECHA = "Inscripción fuera de fecha";
    public static final String YA_INSCRIPTO = "El participante ya está inscripto";
    public static final String FIN_ANTES_DE_INICIO = "La fecha de clausura no puede ser anterior a la de apertura";

    public Concurso(LocalDate fechaApertura, LocalDate fechaClausura) {
        if (fechaClausura.isBefore(fechaApertura)) {
            throw new IllegalArgumentException(FIN_ANTES_DE_INICIO);
        }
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

        //si es el dia de la apertura, puntos extra
        if (hoy.isEqual(fechaApertura)) {
            participante.sumarPuntos(10);
        }

    }


}