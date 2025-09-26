package ChainofResponsibility;

import java.util.*;

// Clase que representa la solicitud de tutoría
class Solicitud {
    private String alumno;     // nombre del alumno que pide la tutoría
    private String tema;       // tema de la tutoría
    private int nivel;         // 1 = fácil, 2 = medio, 3+ = complejo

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
        // toString sencillo para imprimir la solicitud de forma legible
        return "Solicitud{alumno='" + alumno + "', tema='" + tema + "', nivel=" + nivel + "}";
    }
}
