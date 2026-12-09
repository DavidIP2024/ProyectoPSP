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
}