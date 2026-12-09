
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class Servidor {

    public static final int PUERTO = 5813;

    public static void main(String[] args) {

        RegistroCompartido registro = new RegistroCompartido();

        try (ServerSocket servidor = new ServerSocket(PUERTO)) {

            System.out.println("Servidor iniciado en el puerto " + PUERTO);

            while (true) {

                Socket cliente = servidor.accept();

                System.out.println("Cliente conectado: "
                        + cliente.getInetAddress().getHostAddress());

                ManejadorCliente manejador =
                        new ManejadorCliente(cliente, registro);

                Thread hilo = new Thread(manejador);
                hilo.start();
            }

        } catch (IOException e) {
            System.out.println("Error en el servidor: " + e.getMessage());
        }
    }
}
