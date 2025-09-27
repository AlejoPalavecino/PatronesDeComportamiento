import PatronesDeComportamiento.ChainofResponsibility.*;
import PatronesDeComportamiento.Command.*;
import PatronesDeComportamiento.Iterator.*;

public class Main {
    public static void main(String[] args) {

        // 1. Chain of Responsibility
        // 1) Creo los handlers
        Handler asistente = new AsistenteHandler();
        Handler profesor = new ProfesorHandler();
        Handler coordinador = new CoordinadorHandler();

        // 2) Encadenamos: Asistente → Profesor → Coordinador
        asistente.setNext(profesor);
        profesor.setNext(coordinador);

        // 3) Probamos con solicitudes de diferentes “niveles”
        Solicitud s1 = new Solicitud("Alejo", "Intro a Java", 1);
        Solicitud s2 = new Solicitud("Ana", "Patrones de diseño", 2);
        Solicitud s3 = new Solicitud("Lucía", "Optimización de consultas SQL", 3);

        // 4) Iniciamos la cadena SIEMPRE desde el primer eslabón
        asistente.handle(s1);  // Lo resuelve Asistente
        asistente.handle(s2);  // Lo resuelve Profesor
        asistente.handle(s3);  // Lo resuelve Coordinador

        // 2. Command
        // Creamos modelos básicos
        Alumno alejo = new Alumno("Alejo");
        Curso poo = new Curso("Programación Orientada a Objetos");

        // Receiver (lógica real)
        SistemaCursos sistema = new SistemaCursos();

        // Comandos concretos
        Command cmdInscribir = new InscribirseCursoCommand(sistema, alejo, poo);
        Command cmdAbandonar = new AbandonarCursoCommand(sistema, alejo, poo);
        Command cmdCertificado = new SolicitarCertificadoCommand(sistema, alejo, poo);

        // Invoker: piensa esto como un botón que cambia de "acción" según lo que seteemos
        AccionInvoker invoker = new AccionInvoker();

        invoker.setCommand(cmdInscribir);
        invoker.ejecutar(); // inscribe

        invoker.setCommand(cmdCertificado);
        invoker.ejecutar(); // emite certificado

        invoker.setCommand(cmdAbandonar);
        invoker.ejecutar(); // abandona

        // 3. Iterator
        Alumno ana = new Alumno("Ana");
        ana.inscribir(new Curso("POO"));
        ana.inscribir(new Curso("Estructuras de Datos"));
        ana.inscribir(new Curso("Patrones de Diseño"));

        // Pedimos el iterador a Alumno
        CursoIterator it = ana.crearIterator();

        // Recorremos con while, como sugiere el patrón
        while (it.hasNext()) {
            Curso c = it.next();
            System.out.println("Curso de " + ana.getNombre() + ": " + c);
        }
    }
}

        // 4. Mediator

    }
}