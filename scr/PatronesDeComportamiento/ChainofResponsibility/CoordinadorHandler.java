package PatronesDeComportamiento.ChainofResponsibility;

import PatronesDeComportamiento.ChainofResponsibility.Solicitud;

// Tercer nivel: Coordinador maneja el resto (nivel > 2)
public class CoordinadorHandler extends BaseHandler {
    @Override
    public void handle(Solicitud solicitud) {
        // Coordinador acepta todo lo que llegue hasta acá
        System.out.println("Coordinador aprobó la " + solicitud);
    }
}
