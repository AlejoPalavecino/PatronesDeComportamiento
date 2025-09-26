import ChainofResponsibility.*;

public class Main {
    public static void main(String[] args) { System.out.println("Trabajo de patrones de comportamiento 3k10");}
        // 1) Creamos los handlers (eslabones de la cadena)
        Handler asistente = new AsistenteHandler();
        Handler profesor = new ProfesorHandler();
        Handler coordinador = new CoordinadorHandler();

        // 2) Encadenamos: Asistente → Profesor → Coordinador
        asistente.setNext(profesor);
        profesor.setNext(coordinador);

        // 3) Probamos con solicitudes de diferentes “niveles”
        Solicitud s1 = new Solicitud("Ana", "Intro a Java", 1);
        Solicitud s2 = new Solicitud("Luis", "Patrones de diseño", 2);
        Solicitud s3 = new Solicitud("Marta", "Optimización de consultas SQL", 3);

        // 4) Iniciamos la cadena SIEMPRE desde el primer eslabón
        asistente.handle(s1);  // Lo resuelve Asistente
        asistente.handle(s2);  // Lo resuelve Profesor
        asistente.handle(s3);  // Lo resuelve Coordinador
    }
}
}