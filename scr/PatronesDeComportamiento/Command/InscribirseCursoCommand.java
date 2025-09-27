package PatronesDeComportamiento.Command;

public class InscribirseCursoCommand implements Command {
    private SistemaCursos sistema;  // receiver
    private Alumno alumno;
    private Curso curso;

    // Inyectamos todo lo que el comando necesita para ejecutar
    public InscribirseCursoCommand(SistemaCursos sistema, Alumno alumno, Curso curso) {
        this.sistema = sistema;
        this.alumno = alumno;
        this.curso = curso;
    }

    @Override
    public void execute() {
        // El comando delega en el receiver
        sistema.inscribir(alumno, curso);
    }
}
