
import java.util.ArrayList;
import java.util.List;

public class RegistroCompartido {

    private final List<String> historial = new ArrayList<>();

    public synchronized void agregarOperacion(String operacion, String cliente) {
        historial.add(operacion + " [" + cliente + "]");

        if (historial.size() > 10) {
            historial.remove(0);
        }
    }

    public synchronized String obtenerHistorialTexto() {

        if (historial.isEmpty()) {
            return "OK HISTORIAL VACIO";
        }

        StringBuilder texto = new StringBuilder("OK HISTORIAL");

        for (String operacion : historial) {
            texto.append(" || ").append(operacion);
        }

        return texto.toString();
    }
}
