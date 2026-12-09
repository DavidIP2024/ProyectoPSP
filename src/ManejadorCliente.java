import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

public class ManejadorCliente implements Runnable {

    private final Socket socket;
    private final RegistroCompartido registro;

    private double ans;
    private boolean tieneAns;

}