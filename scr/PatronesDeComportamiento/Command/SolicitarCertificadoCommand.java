package PatronesDeComportamiento.Command;

import PatronesDeComportamiento.Entidades.*;

public class SolicitarCertificadoCommand implements Command {
    private SistemaCursos sistema;
    private Alumno alumno;
    private Curso curso;

    public SolicitarCertificadoCommand(SistemaCursos sistema, Alumno alumno, Curso curso) {
        this.sistema = sistema;
        this.alumno = alumno;
        this.curso = curso;
    }

    @Override
    public void execute() {
        sistema.emitirCertificado(alumno, curso);
    }
}
