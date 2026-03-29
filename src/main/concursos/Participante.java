package concursos;

public class Participante {

    private String nombre;
    private int puntos;
    private static int contadorParticipante = 0;
    private int idParticipante;

    public Participante(String nombre) {
        this.nombre = nombre;
        this.idParticipante =  contadorParticipante;
        contadorParticipante ++;
        this.puntos = 0;
    }

    public int getIdParticipante(){
        return idParticipante;
    }

    public void inscribirse(Concurso concurso) {
        concurso.inscribir(this);
    }

    public void sumarPuntos(int cantidad){
        this.puntos += cantidad;
    }

    public int consultarPuntos() {
        return puntos;
    }
}