package ChainofResponsibility;

// Interfaz base del patrón: cada Handler sabe a quién delegar (next)
interface Handler {
    void setNext(Handler next);          // para encadenar el siguiente eslabón
    void handle(Solicitud s);            // procesa o delega la solicitud
}
