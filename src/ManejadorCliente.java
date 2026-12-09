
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

    private String procesarComando(String mensaje) {

        mensaje = mensaje.trim();

        if (mensaje.isEmpty()) {
            return "ERR 400";
        }

        if (mensaje.equalsIgnoreCase("ADIOS")) {
            return "OK ADIOS";
        }

        if (mensaje.equalsIgnoreCase("HISTORIAL")) {
            return registro.obtenerHistorialTexto();
        }

        String[] tokens = mensaje.split("\\s+");

        try {

            double[] numeros = validarTokens(tokens);

            double resultado;

            switch (tokens[0].toUpperCase()) {

                case "SUMA":
                    resultado = numeros[0] + numeros[1];
                    break;

                case "RESTA":
                    resultado = numeros[0] - numeros[1];
                    break;

                case "MULT":
                    resultado = numeros[0] * numeros[1];
                    break;

                case "DIV":

                    if (numeros[1] == 0) {
                        return "ERR 422";
                    }

                    resultado = numeros[0] / numeros[1];
                    break;

                default:
                    return "ERR 400";
            }

            if (!Double.isFinite(resultado)) {
                return "ERR 400";
            }

            ans = resultado;
            tieneAns = true;

            String cliente = socket.getInetAddress().getHostAddress()
                    + ":" + socket.getPort();

            registro.agregarOperacion(
                    tokens[0].toUpperCase() + " " + tokens[1] + " " + tokens[2]
                            + " = " + formatearNumero(resultado),
                    cliente
            );

            return "OK " + formatearNumero(resultado);

        } catch (IllegalStateException e) {
            return "ERR 409";
        } catch (Exception e) {
            return "ERR 400";
        }
    }

    private double[] validarTokens(String[] tokens) {

        if (tokens.length != 3) {
            throw new IllegalArgumentException();
        }

        double[] numeros = new double[2];

        for (int i = 1; i < 3; i++) {

            if (tokens[i].equalsIgnoreCase("ANS")) {

                if (!tieneAns) {
                    throw new IllegalStateException();
                }

                numeros[i - 1] = ans;

            } else {

                numeros[i - 1] = Double.parseDouble(tokens[i]);

                if (!Double.isFinite(numeros[i - 1])) {
                    throw new IllegalArgumentException();
                }
            }
        }

        return numeros;
    }

    private String formatearNumero(double numero) {

        if (numero == (long) numero) {
            return String.valueOf((long) numero);
        }

        return String.format(Locale.US, "%.10f", numero)
                .replaceAll("0+$", "")
                .replaceAll("\\.$", "");
    }
}
