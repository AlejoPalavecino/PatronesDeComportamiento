package PatronesDeComportamiento.ChainofResponsibility;

// Interfaz base del patrón: cada Handler sabe a quién delegar (next)
public interface Handler {
    void setNext(Handler next); // para encadenar el siguiente eslabón
    void handle(Solicitud solicitud); // procesa o delega la solicitud
}
