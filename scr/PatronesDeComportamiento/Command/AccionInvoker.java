package PatronesDeComportamiento.Command;

// Podrías tener una lista/cola de comandos si quisieras "deshacer" o ejecutar varios.
public class AccionInvoker {
    private Command command;

    // seteamos el comando que queremos ejecutar
    public void setCommand(Command command) {
        this.command = command;
    }

    // simulamos un click de botón o una acción de menú
    public void ejecutar() {
        if (command != null) {
            command.execute();
        } else {
            System.out.println("No hay comando configurado.");
        }
    }
}

