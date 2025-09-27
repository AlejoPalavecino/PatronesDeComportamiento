package PatronesDeComportamiento.Command;

public class AbandonarCursoCommand implements Command{
    private SistemaCursos sistema;
    private Alumno alumno;
    private Curso curso;

    public AbandonarCursoCommand(SistemaCursos sistema, Alumno alumno, Curso curso) {
        this.sistema = sistema;
        this.alumno = alumno;
        this.curso = curso;
    }

    @Override
    public void execute() {
        sistema.abandonar(alumno, curso);
    }
}
