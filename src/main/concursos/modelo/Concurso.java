package concursos.modelo;

import concursos.db.ConcursoDAO;
import concursos.db.InscripcionDAO;



//imports necesarios para la version en la que escribia en un txt
// import java.io.FileWriter;
// import java.io.IOException;

import java.time.LocalDate;

public class Concurso {

    private int idConcurso;
    private LocalDate fechaApertura;
    private LocalDate fechaClausura;

    public static final String FUERA_DE_FECHA = "Inscripción fuera de fecha";
    public static final String YA_INSCRIPTO = "El participante ya está inscripto";
    public static final String FIN_ANTES_DE_INICIO = "La fecha de clausura no puede ser anterior a la de apertura";

    // Constructor nuevo
    public Concurso(LocalDate fechaApertura, LocalDate fechaClausura) {
        if (fechaClausura.isBefore(fechaApertura)) {
            throw new IllegalArgumentException(FIN_ANTES_DE_INICIO);
        }
        this.fechaApertura = fechaApertura;
        this.fechaClausura = fechaClausura;
    }

    // Constructor desde BD
    public Concurso(int id, LocalDate apertura, LocalDate clausura) {
        this.idConcurso = id;
        this.fechaApertura = apertura;
        this.fechaClausura = clausura;
    }

    // Guardar
    public void guardar() {
        new ConcursoDAO().guardar(this);
    }

    // NUEVO isInscripto (con BD)
    public boolean isInscripto(Participante participante) {
        if (participante.getIdParticipante() == 0) {
            throw new IllegalStateException("El participante no está");
        }

        InscripcionDAO dao = new InscripcionDAO();
        return dao.existeInscripcion(this.idConcurso, participante.getIdParticipante());
    }

    /*
    para escribir en el txt
     private void escribirTxt(LocalDate fechaInscripcion, int idParticipante){
         try {
             FileWriter writer = new FileWriter("src/main/concursos/datos/ConcursoParticipante.txt", true);
             writer.write(fechaInscripcion + "," + this.idConcurso + "," + idParticipante + "\n");
             writer.close();
         } catch (IOException e) {
             throw new RuntimeException(e);
         }
     }
    */

    // Lógica de inscripcion
    public void inscribir(Participante participante) {

        if (participante.getIdParticipante() == 0) {
            throw new IllegalStateException("El participante debe guardarse antes");
        }

        LocalDate hoy = LocalDate.now();

        if (!estaDentroDeRango(hoy)) {
            throw new IllegalStateException(FUERA_DE_FECHA);
        }

        if (isInscripto(participante)) {
            throw new IllegalStateException(YA_INSCRIPTO);
        }

        //version txt
        //escribirTxt(LocalDate.now(), participante.getIdParticipante());

        InscripcionDAO dao = new InscripcionDAO();
        dao.inscribir(this.idConcurso, participante.getIdParticipante(), hoy);

        if (hoy.isEqual(fechaApertura)) {
            participante.sumarPuntos(10);
        }
    }

    private boolean estaDentroDeRango(LocalDate fecha) {
        return (fecha.isEqual(fechaApertura) || fecha.isAfter(fechaApertura)) &&
                (fecha.isEqual(fechaClausura) || fecha.isBefore(fechaClausura));
    }

    // Getters
    public int getIdConcurso() {
        return idConcurso;
    }

    public LocalDate getFechaApertura() {
        return fechaApertura;
    }

    public LocalDate getFechaClausura() {
        return fechaClausura;
    }

    // Setter para DAO
    public void setIdConcurso(int id) {
        this.idConcurso = id;
    }
}