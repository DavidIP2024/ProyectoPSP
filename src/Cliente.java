
import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class Cliente {

    public static void main(String[] args) {

        try (
                Socket socket = new Socket("localhost", Servidor.PUERTO);

                BufferedReader entrada = new BufferedReader(
                        new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));

                PrintWriter salida = new PrintWriter(
                        socket.getOutputStream(), true, StandardCharsets.UTF_8);

                BufferedReader teclado = new BufferedReader(
                        new InputStreamReader(System.in, StandardCharsets.UTF_8))
        ) {

            System.out.println("Conectado a la calculadora.");

            String comando;

            while (true) {

                System.out.print("> ");

                comando = teclado.readLine();

                if (comando == null) {
                    break;
                }

                salida.println(comando);

                String respuesta = entrada.readLine();

                if (respuesta == null) {
                    System.out.println("El servidor ha cerrado la conexión.");
                    break;
                }

                System.out.println(respuesta);

                if (respuesta.equals("OK ADIOS")) {
                    break;
                }
            }

        } catch (IOException e) {
            System.out.println("No se pudo conectar con el servidor: " + e.getMessage());
        }
    }
}
