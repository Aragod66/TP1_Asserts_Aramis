package concursos.modelo;

import concursos.db.ParticipanteDAO;
import concursos.service.InscripcionRepository;
import org.mailtrap.EmailSender;
import org.mailtrap.EmailService;

public class Participante {

    private int idParticipante;
    private String nombre;
    private int puntos;
    private String mail;

    //  Constructor nuevo
    public Participante(String nombre, String mail) {
        this.nombre = nombre;
        this.mail = mail;
        this.puntos = 0;
    }

    //  Constructor desde BD
    public Participante(int id, String nombre, int puntos, String mail) {
        this.idParticipante = id;
        this.nombre = nombre;
        this.mail = mail;
        this.puntos = puntos;
    }

    //  Guardar
    public void guardar() {
        new ParticipanteDAO().guardar(this);
    }

    //  Lógica inscripcion
    public void inscribirse(Concurso concurso, InscripcionRepository repo, EmailSender emailSender) {
        concurso.inscribir(this, repo, emailSender);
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

    public String getMail() {
        return mail;
    }

    // Setter para DAO
    public void setIdParticipante(int id) {
        this.idParticipante = id;
    }
}