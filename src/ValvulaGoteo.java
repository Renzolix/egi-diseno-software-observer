public class ValvulaGoteo implements ObservadorRiego {
    private final String idValvula;
    private final double umbralApertura;
    private final double umbralCierre;
    private boolean abierta;

    public ValvulaGoteo(String idValvula, double umbralApertura, double umbralCierre) {
        this.idValvula = idValvula;
        this.umbralApertura = umbralApertura;
        this.umbralCierre = umbralCierre;
        this.abierta = false;
    }

    @Override
    public void actualizar(String nombreParcela, double porcentajeHumedad) {
        if (porcentajeHumedad < umbralApertura && !abierta) {
            abierta = true;
            System.out.printf("  -> [Válvula %s] Humedad baja (%.1f%% < %.1f%%). ABRIENDO riego por goteo en %s.%n",
                    idValvula, porcentajeHumedad, umbralApertura, nombreParcela);
        } else if (porcentajeHumedad >= umbralCierre && abierta) {
            abierta = false;
            System.out.printf("  -> [Válvula %s] Humedad óptima alcanzada (%.1f%% >= %.1f%%). CERRANDO riego en %s.%n",
                    idValvula, porcentajeHumedad, umbralCierre, nombreParcela);
        } else {
            System.out.printf("  -> [Válvula %s] Sin cambios (Estado actual: %s).%n",
                    idValvula, abierta ? "ABIERTA" : "CERRADA");
        }
    }
}