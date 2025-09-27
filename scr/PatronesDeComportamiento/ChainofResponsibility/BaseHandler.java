package PatronesDeComportamiento.ChainofResponsibility;

import PatronesDeComportamiento.ChainofResponsibility.Handler;
import PatronesDeComportamiento.ChainofResponsibility.Solicitud;

// Implementación base que ahorra repetir setNext y la delegación
public abstract class BaseHandler implements Handler {
    protected Handler next; // a quién le paso la pelota si yo no puedo

    @Override
    public void setNext(Handler next) {
        this.next = next;
    }

    // Método útil para delegar si existe un "siguiente" en la cadena
    protected void delegar(Solicitud s) {
        if (next != null) {
            next.handle(s);
        } else {
            // Nadie pudo manejarla (último de la cadena)
            System.out.println("Nadie pudo gestionar " + s + ". Se deja registro para revisión.");
        }
    }
}
