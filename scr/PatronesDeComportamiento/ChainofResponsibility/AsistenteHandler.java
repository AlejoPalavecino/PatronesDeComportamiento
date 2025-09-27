package PatronesDeComportamiento.ChainofResponsibility;

import PatronesDeComportamiento.ChainofResponsibility.BaseHandler;
import PatronesDeComportamiento.ChainofResponsibility.Solicitud;

// Primer nivel: Asistente maneja casos simples (nivel <= 1)
public class AsistenteHandler extends BaseHandler {
    @Override
    public void handle(Solicitud solicitud) {
        // Si el nivel es 1 o menos, el asistente acepta la solicitud
        if (solicitud.getNivel() <= 1) {
            System.out.println("Asistente aprobó la " + solicitud);
        } else {
            // Si no puede, delega al siguiente
            System.out.println("Asistente no puedo con " + solicitud + " → paso al siguiente.");
            delegar(solicitud);
        }
    }
}
