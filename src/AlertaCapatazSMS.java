public class AlertaCapatazSMS implements ObservadorRiego {
    private final String nombreCapataz;
    private final String telefono;
    private final double umbralCritico;

    public AlertaCapatazSMS(String nombreCapataz, String telefono, double umbralCritico) {
        this.nombreCapataz = nombreCapataz;
        this.telefono = telefono;
        this.umbralCritico = umbralCritico;
    }

    @Override
    public void actualizar(String nombreParcela, double porcentajeHumedad) {
        if (porcentajeHumedad <= umbralCritico) {
            System.out.printf("  -> [SMS ALERTA -> %s (%s)] ¡ESTRÉS HÍDRICO CRÍTICO en %s! Humedad al %.1f%%.%n",
                    nombreCapataz, telefono, nombreParcela, porcentajeHumedad);
        }
    }
}