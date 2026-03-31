package concursos.modelo;

import concursos.db.ParticipanteDAO;

public class Participante {

    private int idParticipante;
    private String nombre;
    private int puntos;

    //  Constructor nuevo
    public Participante(String nombre) {
        this.nombre = nombre;
        this.puntos = 0;
    }

    //  Constructor desde BD
    public Participante(int id, String nombre, int puntos) {
        this.idParticipante = id;
        this.nombre = nombre;
        this.puntos = puntos;
    }

    //  Guardar
    public void guardar() {
        new ParticipanteDAO().guardar(this);
    }

    //  Lógica inscripcion
    public void inscribirse(Concurso concurso) {
        concurso.inscribir(this);
    }

    public void sumarPuntos(int cantidad) {
        this.puntos += cantidad;

        // persistir cambio
        new ParticipanteDAO().actualizarPuntos(this);
    }

    // Getters
    public int getIdParticipante() {
        return idParticipante;
    }

    public String getNombre() {
        return nombre;
    }

    public int consultarPuntos() {
        return puntos;
    }

    // Setter para DAO
    public void setIdParticipante(int id) {
        this.idParticipante = id;
    }
}