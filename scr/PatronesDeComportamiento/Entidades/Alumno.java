package PatronesDeComportamiento.Entidades;

import java.util.ArrayList;
import java.util.List;

public class Alumno {
    private String nombre;
    private final List<Curso> cursos = new ArrayList<>();

    public Alumno(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public List<Curso> getCursos() { return cursos; }
    public void inscribir(Curso c) { cursos.add(c); }

    @Override
    public String toString() { return "Alumno{" + nombre + "}"; }
}
