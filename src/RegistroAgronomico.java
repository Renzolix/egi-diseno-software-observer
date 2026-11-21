import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RegistroAgronomico implements ObservadorRiego {
    private final List<String> bitacora = new ArrayList<>();
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void actualizar(String nombreParcela, double porcentajeHumedad) {
        String entrada = String.format("[%s] Parcela: %s | Humedad registrada: %.1f%%",
                LocalDateTime.now().format(FORMATO), nombreParcela, porcentajeHumedad);
        bitacora.add(entrada);
        System.out.println("  -> [Bitácora Agronómica] Medición archivada correctamente.");
    }

    public List<String> obtenerHistorial() {
        return Collections.unmodifiableList(bitacora);
    }
}