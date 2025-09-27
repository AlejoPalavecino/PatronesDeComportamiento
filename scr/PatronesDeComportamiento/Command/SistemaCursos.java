package PatronesDeComportamiento.Command;

import PatronesDeComportamiento.Entidades.*;

public class SistemaCursos {
    public void inscribir(Alumno alumno, Curso curso) {
        System.out.println("Inscribiendo a " + alumno.getNombre() + " en " + curso.getNombre());
    }

    public void abandonar(Alumno alumno, Curso curso) {
        System.out.println(alumno.getNombre() + " abandona el curso " + curso.getNombre());
    }

    public void emitirCertificado(Alumno alumno, Curso curso) {
        System.out.println("Emitiendo certificado para " + alumno.getNombre() + " en " + curso.getNombre());
    }
}
