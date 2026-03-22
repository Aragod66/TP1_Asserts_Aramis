package concursos;

public class Participante {

    private int puntos;

    public Participante() {
        this.puntos = 0;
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