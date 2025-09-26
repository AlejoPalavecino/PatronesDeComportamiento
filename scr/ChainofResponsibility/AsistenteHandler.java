package ChainofResponsibility;

// Primer nivel: Asistente maneja casos simples (nivel <= 1)
class AsistenteHandler extends BaseHandler {
    @Override
    public void handle(Solicitud s) {
        // Si el nivel es 1 o menos, el asistente acepta la solicitud
        if (s.getNivel() <= 1) {
            System.out.println("[Asistente] Aprobé la " + s);
        } else {
            // Si no puede, delega al siguiente
            System.out.println("[Asistente] No puedo con " + s + " → paso al siguiente.");
            delegar(s);
        }
    }
}
