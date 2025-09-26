package ChainofResponsibility;

// Tercer nivel: Coordinador maneja el resto (nivel > 2)
class CoordinadorHandler extends BaseHandler {
    @Override
    public void handle(Solicitud s) {
        // Coordinador acepta todo lo que llegue hasta acá
        System.out.println("[Coordinador] Aprobé la " + s);
    }
}
