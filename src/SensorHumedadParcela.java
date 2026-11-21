import java.util.ArrayList;
import java.util.List;

public class SensorHumedadParcela implements SujetoRiego {
    private final String nombreParcela;
    private double humedadActual;
    private final List<ObservadorRiego> observadores;

    public SensorHumedadParcela(String nombreParcela, double humedadInicial) {
        if (nombreParcela == null || nombreParcela.isBlank()) {
            throw new IllegalArgumentException("El nombre de la parcela no puede estar vacío.");
        }
        validarRangoHumedad(humedadInicial);
        this.nombreParcela = nombreParcela;
        this.humedadActual = humedadInicial;
        this.observadores = new ArrayList<>();
    }

    @Override
    public void suscribir(ObservadorRiego observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    @Override
    public void desuscribir(ObservadorRiego observador) {
        observadores.remove(observador);
    }

    @Override
    public void notificarObservadores() {
        // Copia defensiva para evitar ConcurrentModificationException si un observador se desuscribe al ser notificado
        List<ObservadorRiego> copiaSegura = new ArrayList<>(observadores);
        for (ObservadorRiego observador : copiaSegura) {
            observador.actualizar(nombreParcela, humedadActual);
        }
    }

    public void registrarNuevaLectura(double nuevaHumedad) {
        validarRangoHumedad(nuevaHumedad);
        System.out.printf("%n[SENSOR - %s] Nueva medición detectada: %.1f%% de humedad (anterior: %.1f%%)%n",
                nombreParcela, nuevaHumedad, this.humedadActual);
        this.humedadActual = nuevaHumedad;
        notificarObservadores();
    }

    private void validarRangoHumedad(double humedad) {
        if (humedad < 0.0 || humedad > 100.0) {
            throw new IllegalArgumentException("La humedad debe estar entre 0% y 100%.");
        }
    }

    public String getNombreParcela() {
        return nombreParcela;
    }

    public double getHumedadActual() {
        return humedadActual;
    }
}