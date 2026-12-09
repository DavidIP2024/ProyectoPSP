
import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

public class ManejadorCliente implements Runnable {

    private final Socket socket;
    private final RegistroCompartido registro;

    private double ans;
    private boolean tieneAns;


    public ManejadorCliente(Socket socket, RegistroCompartido registro) {
        this.socket = socket;
        this.registro = registro;
        this.ans = 0;
        this.tieneAns = false;
    }

    @Override
    public void run() {

        try (
                BufferedReader entrada = new BufferedReader(
                        new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));

                PrintWriter salida = new PrintWriter(
                        socket.getOutputStream(), true, StandardCharsets.UTF_8)
        ) {

            String mensaje;

            while ((mensaje = entrada.readLine()) != null) {

                String respuesta = procesarComando(mensaje);

                salida.println(respuesta);

                if (respuesta.equals("OK ADIOS")) {
                    break;
                }
            }

        } catch (IOException e) {
            System.out.println("Cliente desconectado.");
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                System.out.println("Error al cerrar la conexión.");
            }
        }
    }

}