package PatronesDeComportamiento.Iterator;

import PatronesDeComportamiento.Entidades.Curso;

import java.util.List;

public class CursoIterator {
    private final List<Curso> cursos;
    private int indice = 0; // empezamos en el primer elemento

    public CursoIterator(List<Curso> cursos) { this.cursos = cursos; }

    // ¿Quedan elementos por recorrer?
    public boolean hasNext() { return indice < cursos.size(); }

    // Devuelve el siguiente curso y avanza el índice
    public Curso next() {

        Curso actual = cursos.get(indice);
        indice = indice + 1; // avanzamos de a uno
        return actual;
    }
}