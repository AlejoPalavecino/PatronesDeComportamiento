package PatronesDeComportamiento.ChainofResponsibility;

import PatronesDeComportamiento.Entidades.*;

public class Solicitud {
    private Alumno alumno;
    private Curso curso;
    private String tema;
    private int nivel;  // 1 = fácil, 2 = medio, 3+ = complejo

    public Solicitud(String alumno, String tema, int nivel) {
        this.alumno = alumno;
        this.tema = tema;
        this.nivel = nivel;
    }

    public String getAlumno() { return alumno; }
    public String getTema() { return tema; }
    public int getNivel() { return nivel; }

    @Override
    public String toString() {
        // toString para imprimir la solicitud de forma legible
        return "Solicitud{alumno='" + alumno + "', tema='" + tema + "', nivel=" + nivel + "}";
    }
}
