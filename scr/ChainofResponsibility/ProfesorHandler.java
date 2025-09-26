package ChainofResponsibility;

// Segundo nivel: Profesor maneja casos medios (nivel <= 2)
class ProfesorHandler extends BaseHandler {
    @Override
    public void handle(Solicitud s) {
        if (s.getNivel() <= 2) {
            System.out.println("[Profesor] Aprobé la " + s);
        } else {
            System.out.println("[Profesor] No puedo con " + s + " → paso al siguiente.");
            delegar(s);
        }
    }
}
