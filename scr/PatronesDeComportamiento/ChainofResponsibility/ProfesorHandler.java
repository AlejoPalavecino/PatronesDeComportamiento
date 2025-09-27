package PatronesDeComportamiento.ChainofResponsibility;

// Segundo nivel: Profesor maneja casos medios (nivel <= 2)
public class ProfesorHandler extends BaseHandler {
    @Override
    public void handle(Solicitud solicitud) {
        if (solicitud.getNivel() <= 2) {
            System.out.println("Profesor aprobó la " + solicitud);
        } else {
            System.out.println("Profesor no puedo con " + solicitud + " → paso al siguiente.");
            delegar(solicitud);
        }
    }
}
